package com.codetiger.pipeline.controller;

import com.codetiger.pipeline.dto.PipelineRequest;
import com.codetiger.pipeline.dto.PipelineResponse;
import com.codetiger.pipeline.model.PipelineExecution;
import com.codetiger.pipeline.service.PipelineService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pipelines")
@RequiredArgsConstructor
public class PipelineController {

    private final PipelineService pipelineService;

    @PostMapping
    public ResponseEntity<PipelineResponse> createPipeline(@Valid @RequestBody PipelineRequest request) {
        return ResponseEntity.ok(pipelineService.createPipeline(request));
    }

    @GetMapping
    public ResponseEntity<List<PipelineResponse>> getAllPipelines() {
        return ResponseEntity.ok(pipelineService.getAllPipelines());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PipelineResponse> getPipeline(@PathVariable Long id) {
        return ResponseEntity.ok(pipelineService.getPipeline(id));
    }

    @PostMapping("/{id}/trigger")
    public ResponseEntity<PipelineExecution> triggerPipeline(@PathVariable Long id) {
        return ResponseEntity.ok(pipelineService.triggerPipeline(id));
    }
}
