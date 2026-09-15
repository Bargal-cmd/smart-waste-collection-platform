package com.smartwaste.tracking.route;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Component;

import com.smartwaste.tracking.route.model.RouteData;

@Component
public class RouteCache {

    private final Map<UUID, RouteData> routes =
            new ConcurrentHashMap<>();

    public void put(RouteData route) {
        routes.put(route.getRouteId(), route);
    }

    public void remove(UUID routeId) {
        routes.remove(routeId);
    }

    public RouteData get(UUID routeId) {
        return routes.get(routeId);
    }

    public Map<UUID, RouteData> getAll() {
        return Map.copyOf(routes);
    }

    public List<RouteData> findByAreaId(UUID areaId) {

        return routes.values()
                .stream()
                .filter(route -> areaId.equals(route.getAreaId()))
                .toList();
    }
    public RouteData getByVehicleId(UUID vehicleId) {

        if (vehicleId == null) {
            return null;
        }

        return routes.values()
                .stream()
                .filter(route ->
                        vehicleId.equals(route.getAssignedVehicleId()))
                .findFirst()
                .orElse(null);
    }
}