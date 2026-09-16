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
public class RouteDeviationEvent {

    private UUID eventId;

    private UUID vehicleId;

    private UUID routeId;

    private Double latitude;

    private Double longitude;

    private Double distanceFromRoute;

    private Double deviationThreshold;

    private EventType eventType;

    private LocalDateTime eventTime;
}