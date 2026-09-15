package com.smartwaste.common.kafka.event;

import java.time.LocalDateTime;
import java.util.UUID;

import com.smartwaste.common.kafka.enums.EventType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RouteEvent {

    private UUID routeId;

    private String routeCode;

    private String routeName;

    private String startLocation;

    private String endLocation;

    private Double totalDistance;

    private Integer estimatedDuration;

    private UUID areaId;

    private UUID assignedVehicleId;

    private String status;

    private EventType eventType;

    private LocalDateTime eventTime;
}