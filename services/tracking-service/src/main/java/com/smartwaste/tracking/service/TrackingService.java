package com.smartwaste.tracking.service;

import java.util.UUID;

import com.smartwaste.tracking.dto.request.CreateLocationRequest;
import com.smartwaste.tracking.dto.response.LocationResponse;
import com.smartwaste.tracking.dto.response.PageResponse;

public interface TrackingService {

    LocationResponse updateLocation(
            CreateLocationRequest request);

    LocationResponse getCurrentLocation(
            UUID vehicleId);

    PageResponse<LocationResponse> getLocationHistory(
            UUID vehicleId,
            int page,
            int size);
    PageResponse<LocationResponse> getCurrentLocationsByArea(
            UUID areaId);
}