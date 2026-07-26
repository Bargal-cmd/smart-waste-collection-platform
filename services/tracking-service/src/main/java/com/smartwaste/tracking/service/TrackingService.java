package com.smartwaste.tracking.service;

import java.util.List;
import java.util.UUID;

import com.smartwaste.tracking.dto.request.CreateLocationRequest;
import com.smartwaste.tracking.dto.response.LocationResponse;

public interface TrackingService {

    LocationResponse updateLocation(CreateLocationRequest request);

    LocationResponse getCurrentLocation(UUID vehicleId);

    List<LocationResponse> getLocationHistory(UUID vehicleId);
}