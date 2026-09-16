package com.smartwaste.tracking.route.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import com.smartwaste.tracking.dto.response.PageResponse;
import com.smartwaste.tracking.route.dto.RouteHistoryPointResponse;
import com.smartwaste.tracking.route.dto.VehicleRouteHistoryResponse;

public interface VehicleRouteHistoryService {

    PageResponse<VehicleRouteHistoryResponse> getByVehicleId(
            UUID vehicleId,
            int page,
            int size
    );

    PageResponse<VehicleRouteHistoryResponse> getByRouteId(
            UUID routeId,
            int page,
            int size
    );

    PageResponse<VehicleRouteHistoryResponse> getByVehicleAndTimeRange(
            UUID vehicleId,
            LocalDateTime start,
            LocalDateTime end,
            int page,
            int size
    );
    PageResponse<RouteHistoryPointResponse> getPlayback(
            UUID vehicleId,
            int page,
            int size
    );
}