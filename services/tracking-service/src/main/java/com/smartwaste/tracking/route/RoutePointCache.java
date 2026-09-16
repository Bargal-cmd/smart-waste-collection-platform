package com.smartwaste.tracking.route;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Component;

import com.smartwaste.tracking.route.model.RoutePointData;

@Component
public class RoutePointCache {

    private final Map<UUID, Map<UUID, RoutePointData>> routePoints =
            new ConcurrentHashMap<>();

    public void put(RoutePointData point) {

        routePoints
                .computeIfAbsent(
                        point.getRouteId(),
                        key -> new ConcurrentHashMap<>()
                )
                .put(point.getPointId(), point);
    }

    public void remove(UUID routeId, UUID pointId) {

        Map<UUID, RoutePointData> points =
                routePoints.get(routeId);

        if (points == null) {
            return;
        }

        points.remove(pointId);

        if (points.isEmpty()) {
            routePoints.remove(routeId);
        }
    }

    public List<RoutePointData> getByRouteId(UUID routeId) {

        Map<UUID, RoutePointData> points =
                routePoints.get(routeId);

        if (points == null) {
            return Collections.emptyList();
        }

        return points.values()
                .stream()
                .sorted(
                        Comparator.comparing(
                                RoutePointData::getSequence
                        )
                )
                .toList();
    }

    public void removeRoute(UUID routeId) {
        routePoints.remove(routeId);
    }

    public void clear() {
        routePoints.clear();
    }
}