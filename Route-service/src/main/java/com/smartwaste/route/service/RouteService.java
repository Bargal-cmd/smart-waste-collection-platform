package com.smartwaste.route.service;

import java.util.List;
import java.util.UUID;

import com.smartwaste.route.dto.request.CreateRouteRequest;
import com.smartwaste.route.dto.request.UpdateRouteRequest;
import com.smartwaste.route.dto.response.RouteResponse;

public interface RouteService {

    RouteResponse createRoute(CreateRouteRequest request);

    RouteResponse getRouteById(UUID id);

    List<RouteResponse> getAllRoutes();

    RouteResponse updateRoute(UUID id, UpdateRouteRequest request);

    void deleteRoute(UUID id);

}