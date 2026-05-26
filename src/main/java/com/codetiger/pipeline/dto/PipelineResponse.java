package com.codetiger.pipeline.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class PipelineResponse {
    private Long id;
    private String name;
    private String description;
    private List<StageResponse> stages;
}
