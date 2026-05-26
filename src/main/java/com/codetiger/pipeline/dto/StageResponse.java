package com.codetiger.pipeline.dto;

import com.codetiger.pipeline.model.StageType;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class StageResponse {
    private Long id;
    private String name;
    private StageType type;
    private Integer stageOrder;
}
