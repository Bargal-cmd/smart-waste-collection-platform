
package com.smartwaste.tracking.geofence;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class RouteGeofenceCache {

    private final ConcurrentHashMap<UUID, Set<UUID>> routeGeofences =
            new ConcurrentHashMap<>();

    public void addGeofence(UUID routeId, UUID geofenceId) {

        routeGeofences
                .computeIfAbsent(
                        routeId,
                        key -> ConcurrentHashMap.newKeySet()
                )
                .add(geofenceId);
    }

    public void removeGeofence(UUID routeId, UUID geofenceId) {

        Set<UUID> geofenceIds = routeGeofences.get(routeId);

        if (geofenceIds == null) {
            return;
        }

        geofenceIds.remove(geofenceId);

        if (geofenceIds.isEmpty()) {
            routeGeofences.remove(routeId);
        }
    }

    public Set<UUID> getGeofenceIds(UUID routeId) {

        Set<UUID> geofenceIds = routeGeofences.get(routeId);

        if (geofenceIds == null) {
            return Collections.emptySet();
        }

        return Set.copyOf(geofenceIds);
    }

    public void removeRoute(UUID routeId) {
        routeGeofences.remove(routeId);
    }

    public void clear() {
        routeGeofences.clear();
    }
}