package com.smartwaste.route.geofence.service;

import com.smartwaste.route.geofence.entity.Geofence;

import java.util.List;
import java.util.UUID;

public interface RouteGeofenceService {

    void assignGeofenceToRoute(
            UUID routeId,
            UUID geofenceId
    );

    List<Geofence> getGeofencesByRouteId(
            UUID routeId
    );

    void removeGeofenceFromRoute(
            UUID routeId,
            UUID geofenceId
    );
}