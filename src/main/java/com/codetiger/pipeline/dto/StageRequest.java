package com.codetiger.pipeline.dto;

import com.codetiger.pipeline.model.StageType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class StageRequest {
    @NotBlank(message = "Stage name is required")
    private String name;

    @NotNull(message = "Stage type is required")
    private StageType type;

    @NotNull(message = "Stage order is required")
    private Integer stageOrder;
}
