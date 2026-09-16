package com.smartwaste.route.routepoint.service;

import java.util.List;
import java.util.UUID;

import com.smartwaste.route.routepoint.dto.CreateRoutePointRequest;
import com.smartwaste.route.routepoint.dto.RoutePointResponse;

public interface RoutePointService {

    RoutePointResponse addPoint(
            UUID routeId,
            CreateRoutePointRequest request
    );

    List<RoutePointResponse> getRoutePoints(
            UUID routeId
    );

    void deletePoint(UUID pointId);
}