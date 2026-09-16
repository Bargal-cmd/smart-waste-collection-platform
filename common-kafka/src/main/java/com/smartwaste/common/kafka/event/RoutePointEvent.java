package com.smartwaste.common.kafka.event;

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
public class RoutePointEvent {

    private UUID pointId;

    private UUID routeId;

    private Integer sequence;

    private Double latitude;

    private Double longitude;

    private EventType eventType;
}