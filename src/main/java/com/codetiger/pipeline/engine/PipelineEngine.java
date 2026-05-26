package com.codetiger.pipeline.engine;

import com.codetiger.pipeline.model.ExecutionStatus;
import com.codetiger.pipeline.model.PipelineExecution;
import com.codetiger.pipeline.model.StageExecution;
import com.codetiger.pipeline.repository.PipelineExecutionRepository;
import com.codetiger.pipeline.repository.StageExecutionRepository;
import jakarta.annotation.PreDestroy;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
@Slf4j
public class PipelineEngine {

    private final PipelineExecutionRepository executionRepository;
    private final StageExecutionRepository stageExecutionRepository;
    private final SseService sseService;

    // A thread pool for parallel pipeline executions
    private final ExecutorService executorService = Executors.newFixedThreadPool(10);

    public void submitExecution(PipelineExecution execution) {
        executorService.submit(() -> runPipeline(execution.getId()));
    }

    private void runPipeline(Long executionId) {
        PipelineExecution execution = executionRepository.findById(executionId).orElseThrow();
        
        execution.setStatus(ExecutionStatus.RUNNING);
        execution.setStartTime(LocalDateTime.now());
        executionRepository.save(execution);
        
        emitStatusUpdate(executionId, "PIPELINE_STATUS", ExecutionStatus.RUNNING);

        boolean hasFailedStage = false;

        for (StageExecution stage : execution.getStageExecutions()) {
            if (hasFailedStage) {
                updateStageStatus(stage, ExecutionStatus.CANCELLED, "Cancelled due to previous stage failure.");
                continue;
            }

            try {
                runStage(stage, executionId);
            } catch (Exception e) {
                log.error("Stage failed: " + stage.getName(), e);
                hasFailedStage = true;
            }
        }

        execution.setEndTime(LocalDateTime.now());
        execution.setStatus(hasFailedStage ? ExecutionStatus.FAILED : ExecutionStatus.PASSED);
        executionRepository.save(execution);

        emitStatusUpdate(executionId, "PIPELINE_STATUS", execution.getStatus());
        emitStatusUpdate(executionId, "PIPELINE_END", "Pipeline execution finished with status: " + execution.getStatus());
    }

    private void runStage(StageExecution stage, Long executionId) throws Exception {
        updateStageStatus(stage, ExecutionStatus.RUNNING, "Starting stage: " + stage.getName());
        
        // Simulating stage execution work
        int steps = 5;
        for (int i = 1; i <= steps; i++) {
            Thread.sleep(1000); // simulate delay
            String logLine = String.format("[%s] Execution step %d/%d completed successfully.", stage.getName(), i, steps);
            appendStageLog(stage, logLine);
            emitStatusUpdate(executionId, "STAGE_LOG", logLine);
            
            // Random failure simulation could be added here, but let's keep it robust and predictable for now
            // or maybe based on stage name if we want to demonstrate failure.
            if ("FailMe".equalsIgnoreCase(stage.getName()) && i == 3) {
                String errorLog = "FATAL ERROR in stage: " + stage.getName();
                appendStageLog(stage, errorLog);
                emitStatusUpdate(executionId, "STAGE_LOG", errorLog);
                updateStageStatus(stage, ExecutionStatus.FAILED, "Stage execution failed.");
                throw new RuntimeException("Simulated failure in stage " + stage.getName());
            }
        }

        updateStageStatus(stage, ExecutionStatus.PASSED, "Stage completed successfully.");
    }

    private void updateStageStatus(StageExecution stage, ExecutionStatus status, String initialLog) {
        stage.setStatus(status);
        if (status == ExecutionStatus.RUNNING) {
            stage.setStartTime(LocalDateTime.now());
        } else if (status == ExecutionStatus.PASSED || status == ExecutionStatus.FAILED || status == ExecutionStatus.CANCELLED) {
            stage.setEndTime(LocalDateTime.now());
        }
        stageExecutionRepository.save(stage);
        
        appendStageLog(stage, initialLog);
        emitStatusUpdate(stage.getPipelineExecution().getId(), "STAGE_STATUS", 
                String.format("Stage %s status changed to %s", stage.getName(), status));
    }

    private void appendStageLog(StageExecution stage, String newLog) {
        String currentLogs = stage.getLogs() == null ? "" : stage.getLogs();
        stage.setLogs(currentLogs + newLog + "\n");
        stageExecutionRepository.save(stage);
    }

    private void emitStatusUpdate(Long executionId, String eventName, Object data) {
        sseService.emitEvent(executionId, eventName, data);
    }

    @PreDestroy
    public void shutdown() {
        executorService.shutdown();
        try {
            if (!executorService.awaitTermination(60, TimeUnit.SECONDS)) {
                executorService.shutdownNow();
            }
        } catch (InterruptedException ex) {
            executorService.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}
