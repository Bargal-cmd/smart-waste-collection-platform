package com.smartwaste.route.kafka.mapper;

import java.time.LocalDateTime;

import org.springframework.stereotype.Component;

import com.smartwaste.common.kafka.enums.EventType;
import com.smartwaste.common.kafka.event.RouteEvent;
import com.smartwaste.route.entity.Route;

@Component
public class RouteEventMapper {

    public RouteEvent toRouteEvent(
            Route route,
            EventType eventType) {

        return RouteEvent.builder()
                .routeId(route.getId())
                .routeCode(route.getRouteCode())
                .routeName(route.getRouteName())
                .startLocation(route.getStartLocation())
                .endLocation(route.getEndLocation())
                .totalDistance(route.getTotalDistance())
                .estimatedDuration(route.getEstimatedDuration())
                .areaId(route.getAreaId())
                .assignedVehicleId(route.getAssignedVehicleId())
                .status(route.getStatus().name())
                .eventType(eventType)
                .eventTime(LocalDateTime.now())
                .build();
    }
}