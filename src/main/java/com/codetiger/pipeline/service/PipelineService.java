package com.codetiger.pipeline.service;

import com.codetiger.pipeline.dto.PipelineRequest;
import com.codetiger.pipeline.dto.PipelineResponse;
import com.codetiger.pipeline.dto.StageRequest;
import com.codetiger.pipeline.dto.StageResponse;
import com.codetiger.pipeline.engine.PipelineEngine;
import com.codetiger.pipeline.model.Pipeline;
import com.codetiger.pipeline.model.PipelineExecution;
import com.codetiger.pipeline.model.Stage;
import com.codetiger.pipeline.model.StageExecution;
import com.codetiger.pipeline.repository.PipelineExecutionRepository;
import com.codetiger.pipeline.repository.PipelineRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PipelineService {

    private final PipelineRepository pipelineRepository;
    private final PipelineExecutionRepository executionRepository;
    private final PipelineEngine pipelineEngine;

    @Transactional
    public PipelineResponse createPipeline(PipelineRequest request) {
        Pipeline pipeline = Pipeline.builder()
                .name(request.getName())
                .description(request.getDescription())
                .build();

        for (StageRequest sr : request.getStages()) {
            Stage stage = Stage.builder()
                    .name(sr.getName())
                    .type(sr.getType())
                    .stageOrder(sr.getStageOrder())
                    .build();
            pipeline.addStage(stage);
        }

        Pipeline saved = pipelineRepository.save(pipeline);
        return mapToResponse(saved);
    }

    public List<PipelineResponse> getAllPipelines() {
        return pipelineRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public PipelineResponse getPipeline(Long id) {
        Pipeline pipeline = pipelineRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pipeline not found"));
        return mapToResponse(pipeline);
    }

    @Transactional
    public PipelineExecution triggerPipeline(Long id) {
        Pipeline pipeline = pipelineRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pipeline not found"));

        PipelineExecution execution = PipelineExecution.builder()
                .pipeline(pipeline)
                .build();

        for (Stage stage : pipeline.getStages()) {
            StageExecution stageExecution = StageExecution.builder()
                    .name(stage.getName())
                    .type(stage.getType())
                    .stageOrder(stage.getStageOrder())
                    .build();
            execution.addStageExecution(stageExecution);
        }

        PipelineExecution savedExecution = executionRepository.save(execution);

        // Submit to engine for async execution
        pipelineEngine.submitExecution(savedExecution);

        return savedExecution;
    }

    public PipelineExecution getExecutionStatus(Long executionId) {
        return executionRepository.findById(executionId)
                .orElseThrow(() -> new RuntimeException("Execution not found"));
    }

    private PipelineResponse mapToResponse(Pipeline pipeline) {
        List<StageResponse> stages = pipeline.getStages().stream()
                .map(s -> StageResponse.builder()
                        .id(s.getId())
                        .name(s.getName())
                        .type(s.getType())
                        .stageOrder(s.getStageOrder())
                        .build())
                .collect(Collectors.toList());

        return PipelineResponse.builder()
                .id(pipeline.getId())
                .name(pipeline.getName())
                .description(pipeline.getDescription())
                .stages(stages)
                .build();
    }
}
