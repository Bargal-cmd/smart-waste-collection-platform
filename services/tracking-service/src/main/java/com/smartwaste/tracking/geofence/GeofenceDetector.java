package com.smartwaste.tracking.geofence;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Component;

import com.smartwaste.common.kafka.enums.EventType;
import com.smartwaste.common.kafka.geofence.GeofenceTransitionEvent;
import com.smartwaste.tracking.geofence.kafka.GeofenceTransitionEventProducer;
import com.smartwaste.tracking.geofence.model.GeofenceData;
import com.smartwaste.tracking.route.RouteCache;
import com.smartwaste.tracking.route.model.RouteData;



import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class GeofenceDetector {

    private final GeofenceCache geofenceCache;

    private final GeofenceTransitionEventProducer producer;

    private final RouteCache routeCache;
    private final RouteGeofenceCache routeGeofenceCache;
    /*
     * Key   = vehicleId + geofenceId
     * Value = whether vehicle was inside the geofence
     */
    private final Map<VehicleGeofenceKey, Boolean> vehicleStates =
            new ConcurrentHashMap<>();

public void detect(
        UUID vehicleId,
        double latitude,
        double longitude) {

    System.out.println(
            "========== GEOFENCE DETECTOR CALLED ==========" +
            " vehicleId=" + vehicleId +
            " lat=" + latitude +
            " lon=" + longitude
    );

    log.info(
            "Geofence detection started: vehicleId={}, latitude={}, longitude={}",
            vehicleId,
            latitude,
            longitude
    );

    // 1. Find the route assigned to this vehicle
    RouteData route = routeCache.getByVehicleId(vehicleId);

    if (route == null) {

        log.info(
                "No route assigned to vehicle: vehicleId={}",
                vehicleId
        );

        return;
    }

    UUID routeId = route.getRouteId();

    log.info(
            "Vehicle route resolved: vehicleId={}, routeId={}, routeCode={}",
            vehicleId,
            routeId,
            route.getRouteCode()
    );

    // 2. Get geofences belonging to this route
    Set<UUID> geofenceIds =
            routeGeofenceCache.getGeofenceIds(routeId);

    if (geofenceIds.isEmpty()) {

        log.info(
                "No geofences assigned to route: routeId={}",
                routeId
        );

        return;
    }

    log.info(
            "Route geofences resolved: routeId={}, geofenceCount={}",
            routeId,
            geofenceIds.size()
    );

    // 3. Check only route-specific geofences
    for (UUID geofenceId : geofenceIds) {

        GeofenceData geofence =
                geofenceCache.get(geofenceId);

        if (geofence == null) {

            log.warn(
                    "Geofence not found in cache: geofenceId={}",
                    geofenceId
            );

            continue;
        }

        if (!Boolean.TRUE.equals(geofence.getActive())) {
            continue;
        }

        double distance = calculateDistance(
                latitude,
                longitude,
                geofence.getLatitude(),
                geofence.getLongitude()
        );

        boolean currentlyInside =
                distance <= geofence.getRadius();

        VehicleGeofenceKey key =
                new VehicleGeofenceKey(
                        vehicleId,
                        geofenceId
                );

        Boolean previouslyInside =
                vehicleStates.put(
                        key,
                        currentlyInside
                );

        if (previouslyInside == null) {

            log.info(
                    "Initial geofence state: vehicleId={}, routeId={}, geofenceId={}, inside={}",
                    vehicleId,
                    routeId,
                    geofenceId,
                    currentlyInside
            );

            continue;
        }

        if (!previouslyInside && currentlyInside) {

            log.info(
                    "GEOFENCE ENTERED: vehicleId={}, routeId={}, geofenceId={}, distance={}",
                    vehicleId,
                    routeId,
                    geofenceId,
                    distance
            );

            producer.publish(
                    GeofenceTransitionEvent.builder()
                            .eventId(UUID.randomUUID())
                            .vehicleId(vehicleId)
                            .geofenceId(geofenceId)
                            .geofenceName(geofence.getName())
                            .latitude(latitude)
                            .longitude(longitude)
                            .distance(distance)
                            .eventType(EventType.GEOFENCE_ENTERED)
                            .eventTime(LocalDateTime.now())
                            .build()
            );
        }

        if (previouslyInside && !currentlyInside) {

            log.info(
                    "GEOFENCE EXITED: vehicleId={}, routeId={}, geofenceId={}, distance={}",
                    vehicleId,
                    routeId,
                    geofenceId,
                    distance
            );

            producer.publish(
                    GeofenceTransitionEvent.builder()
                            .eventId(UUID.randomUUID())
                            .vehicleId(vehicleId)
                            .geofenceId(geofenceId)
                            .geofenceName(geofence.getName())
                            .latitude(latitude)
                            .longitude(longitude)
                            .distance(distance)
                            .eventType(EventType.GEOFENCE_EXITED)
                            .eventTime(LocalDateTime.now())
                            .build()
            );
        }
    }
}

    private double calculateDistance(
            double latitude1,
            double longitude1,
            double latitude2,
            double longitude2) {

        final double earthRadius = 6371000.0;

        double latDistance =
                Math.toRadians(latitude2 - latitude1);

        double lonDistance =
                Math.toRadians(longitude2 - longitude1);

        double a =
                Math.sin(latDistance / 2)
                        * Math.sin(latDistance / 2)
                + Math.cos(Math.toRadians(latitude1))
                        * Math.cos(Math.toRadians(latitude2))
                        * Math.sin(lonDistance / 2)
                        * Math.sin(lonDistance / 2);

        double c =
                2 * Math.atan2(
                        Math.sqrt(a),
                        Math.sqrt(1 - a)
                );

        return earthRadius * c;
    }

    private record VehicleGeofenceKey(
            UUID vehicleId,
            UUID geofenceId
    ) {
    }
}