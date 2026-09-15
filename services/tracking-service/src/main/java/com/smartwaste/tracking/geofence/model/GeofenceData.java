package com.smartwaste.tracking.geofence.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GeofenceData {

    private UUID id;

    private String name;

    private Double latitude;

    private Double longitude;

    private Double radius;

    private Boolean active;
}