package com.smartwaste.route.geofence.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
public class GeofenceResponse {

    private UUID id;

    private String name;

    private Double latitude;

    private Double longitude;

    private Double radius;

    private Boolean active;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}