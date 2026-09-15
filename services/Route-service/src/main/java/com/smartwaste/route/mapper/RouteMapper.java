package com.smartwaste.route.mapper;

import java.time.LocalDateTime;

import org.springframework.stereotype.Component;

import com.smartwaste.route.dto.request.CreateRouteRequest;
import com.smartwaste.route.dto.response.RouteResponse;
import com.smartwaste.route.entity.Route;

@Component
public class RouteMapper {

    public Route toEntity(CreateRouteRequest request) {

        return Route.builder()
                .routeCode(request.getRouteCode())
                .routeName(request.getRouteName())
                .startLocation(request.getStartLocation())
                .endLocation(request.getEndLocation())
                .totalDistance(request.getTotalDistance())
                .estimatedDuration(request.getEstimatedDuration())
                .areaId(request.getAreaId())
                .assignedVehicleId(request.getAssignedVehicleId())
                .status(request.getStatus())
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
    }

    public RouteResponse toResponse(Route route) {

        return RouteResponse.builder()
                .id(route.getId())
                .routeCode(route.getRouteCode())
                .routeName(route.getRouteName())
                .startLocation(route.getStartLocation())
                .endLocation(route.getEndLocation())
                .totalDistance(route.getTotalDistance())
                .estimatedDuration(route.getEstimatedDuration())
                .areaId(route.getAreaId())
                .assignedVehicleId(route.getAssignedVehicleId())
                .status(route.getStatus())
                .createdAt(route.getCreatedAt())
                .updatedAt(route.getUpdatedAt())
                .build();
    }
}