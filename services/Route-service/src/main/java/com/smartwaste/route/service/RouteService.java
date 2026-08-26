package com.smartwaste.route.service;

import java.util.UUID;

import com.smartwaste.route.dto.request.CreateRouteRequest;
import com.smartwaste.route.dto.request.UpdateRouteRequest;
import com.smartwaste.route.dto.response.PageResponse;
import com.smartwaste.route.dto.response.RouteResponse;

public interface RouteService {

    RouteResponse createRoute(
            CreateRouteRequest request);

    RouteResponse getRouteById(
            UUID id);

    PageResponse<RouteResponse> getAllRoutes(
            int page,
            int size,
            String sort);

    RouteResponse updateRoute(
            UUID id,
            UpdateRouteRequest request);

    void deleteRoute(UUID id);
}