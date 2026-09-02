package com.smartwaste.route.geofence.service;

import com.smartwaste.route.dto.response.PageResponse;
import com.smartwaste.route.geofence.dto.CreateGeofenceRequest;
import com.smartwaste.route.geofence.dto.GeofenceResponse;
import com.smartwaste.route.geofence.dto.UpdateGeofenceRequest;


import java.util.UUID;

public interface GeofenceService {

    GeofenceResponse createGeofence(CreateGeofenceRequest request);

    GeofenceResponse getGeofenceById(UUID id);

    PageResponse<GeofenceResponse> getAllGeofences(int page, int size);

    GeofenceResponse updateGeofence(
            UUID id,
            UpdateGeofenceRequest request);

    void deleteGeofence(UUID id);
}