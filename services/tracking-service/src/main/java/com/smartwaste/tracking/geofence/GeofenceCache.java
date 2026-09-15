package com.smartwaste.tracking.geofence;

import com.smartwaste.tracking.geofence.model.GeofenceData;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class GeofenceCache {

    private final Map<UUID, GeofenceData> geofences =
            new ConcurrentHashMap<>();

    public void put(GeofenceData geofence) {
        geofences.put(geofence.getId(), geofence);
    }

    public void remove(UUID geofenceId) {
        geofences.remove(geofenceId);
    }

    public GeofenceData get(UUID geofenceId) {
        return geofences.get(geofenceId);
    }

    public Map<UUID, GeofenceData> getAll() {
        return Map.copyOf(geofences);
    }
}