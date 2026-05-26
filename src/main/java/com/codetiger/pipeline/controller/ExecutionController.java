package com.codetiger.pipeline.controller;

import com.codetiger.pipeline.engine.SseService;
import com.codetiger.pipeline.model.PipelineExecution;
import com.codetiger.pipeline.service.PipelineService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

@RestController
@RequestMapping("/api/executions")
@RequiredArgsConstructor
public class ExecutionController {

    private final PipelineService pipelineService;
    private final SseService sseService;

    @GetMapping("/{id}")
    public ResponseEntity<PipelineExecution> getExecutionStatus(@PathVariable Long id) {
        return ResponseEntity.ok(pipelineService.getExecutionStatus(id));
    }

    @GetMapping(value = "/{id}/stream", produces = "text/event-stream")
    public SseEmitter streamExecutionEvents(@PathVariable Long id) {
        // Validate execution exists before subscribing
        pipelineService.getExecutionStatus(id);
        return sseService.subscribe(id);
    }
}
