package com.smartwaste.tracking.dto.response;

import java.time.LocalDateTime;
import java.util.UUID;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LocationResponse {

    private UUID id;

    private UUID vehicleId;

    private Double latitude;

    private Double longitude;

    private Double speed;

    private Double heading;

    private LocalDateTime locationTime;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}