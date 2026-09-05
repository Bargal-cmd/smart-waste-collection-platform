package com.smartwaste.route.dto.response;

import java.time.LocalDateTime;
import java.util.UUID;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AreaResponse {

    private UUID id;
    private String areaCode;
    private String areaName;
    private UUID corporationId;
    private Boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}