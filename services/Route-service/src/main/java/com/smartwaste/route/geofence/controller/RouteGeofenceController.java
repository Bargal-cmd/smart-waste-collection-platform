package com.smartwaste.route.geofence.controller;

import com.smartwaste.route.geofence.entity.Geofence;
import com.smartwaste.route.geofence.service.RouteGeofenceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/routes")
@RequiredArgsConstructor
public class RouteGeofenceController {

    private final RouteGeofenceService routeGeofenceService;

    @PostMapping("/{routeId}/geofences/{geofenceId}")
    public ResponseEntity<Void> assignGeofenceToRoute(
            @PathVariable UUID routeId,
            @PathVariable UUID geofenceId
    ) {

        routeGeofenceService.assignGeofenceToRoute(
                routeId,
                geofenceId
        );

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{routeId}/geofences")
    public ResponseEntity<List<Geofence>> getGeofencesByRoute(
            @PathVariable UUID routeId
    ) {

        return ResponseEntity.ok(
                routeGeofenceService.getGeofencesByRouteId(routeId)
        );
    }

    @DeleteMapping("/{routeId}/geofences/{geofenceId}")
    public ResponseEntity<Void> removeGeofenceFromRoute(
            @PathVariable UUID routeId,
            @PathVariable UUID geofenceId
    ) {

        routeGeofenceService.removeGeofenceFromRoute(
                routeId,
                geofenceId
        );

        return ResponseEntity.noContent().build();
    }
}