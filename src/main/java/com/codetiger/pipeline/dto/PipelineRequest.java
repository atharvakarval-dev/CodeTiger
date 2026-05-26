package com.codetiger.pipeline.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.List;

@Data
public class PipelineRequest {
    @NotBlank(message = "Pipeline name is required")
    private String name;

    private String description;

    @NotEmpty(message = "At least one stage is required")
    @Valid
    private List<StageRequest> stages;
}
