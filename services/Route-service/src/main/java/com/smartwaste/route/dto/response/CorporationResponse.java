package com.smartwaste.route.dto.response;

import java.time.LocalDateTime;
import java.util.UUID;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CorporationResponse {

    private UUID id;
    private String corporationCode;
    private String corporationName;
    private Boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}