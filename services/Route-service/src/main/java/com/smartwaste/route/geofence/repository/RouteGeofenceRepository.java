package com.smartwaste.route.geofence.repository;

import com.smartwaste.route.geofence.entity.RouteGeofence;
import com.smartwaste.route.geofence.entity.RouteGeofenceId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface RouteGeofenceRepository
        extends JpaRepository<RouteGeofence, RouteGeofenceId> {

    List<RouteGeofence> findByRouteId(UUID routeId);

    boolean existsByRouteIdAndGeofenceId(
            UUID routeId,
            UUID geofenceId
    );

    void deleteByRouteIdAndGeofenceId(
            UUID routeId,
            UUID geofenceId
    );
}