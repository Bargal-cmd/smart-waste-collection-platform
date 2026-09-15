package com.smartwaste.common.kafka.geofence;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

import com.smartwaste.common.kafka.enums.EventType;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GeofenceEvent {

    private UUID geofenceId;

    private String name;

    private Double latitude;

    private Double longitude;

    private Double radius;

    private Boolean active;

    private EventType eventType;
}