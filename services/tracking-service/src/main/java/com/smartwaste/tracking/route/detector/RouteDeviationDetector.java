package com.smartwaste.tracking.route.detector;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Component;

import com.smartwaste.tracking.route.RoutePointCache;
import com.smartwaste.tracking.route.model.RoutePointData;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class RouteDeviationDetector {

    /*
     * Vehicle is considered deviated when it is
     * more than 100 meters away from the planned route.
     */
    private static final double DEVIATION_THRESHOLD_METERS = 100.0;

    private final RoutePointCache routePointCache;
    
    private final Map<VehicleRouteKey, RouteDeviationState> routeStates =
            new ConcurrentHashMap<>();

    /**
     * Checks whether the vehicle has deviated
     * from the planned route.
     *
     * @param routeId route assigned to the vehicle
     * @param vehicleLatitude current vehicle latitude
     * @param vehicleLongitude current vehicle longitude
     * @return true if vehicle is outside deviation threshold
     */
    public boolean isDeviated(
            UUID routeId,
            double vehicleLatitude,
            double vehicleLongitude) {

        double minimumDistance =
                calculateMinimumDistance(
                        routeId,
                        vehicleLatitude,
                        vehicleLongitude
                );

        /*
         * Route deviation cannot be calculated
         * when fewer than two route points exist.
         */
        if (minimumDistance == Double.MAX_VALUE) {

            log.warn(
                    "Skipping route deviation check: insufficient route points: routeId={}",
                    routeId
            );

            return false;
        }

        boolean deviated =
                minimumDistance > DEVIATION_THRESHOLD_METERS;

        log.info(
                "Route deviation check: routeId={}, vehicleLat={}, vehicleLon={}, minimumDistance={}m, threshold={}m, deviated={}",
                routeId,
                vehicleLatitude,
                vehicleLongitude,
                minimumDistance,
                DEVIATION_THRESHOLD_METERS,
                deviated
        );

        return deviated;
    }
    /**
     * Calculates the minimum distance between the
     * vehicle GPS position and the planned route.
     *
     * The planned route consists of multiple
     * line segments:
     *
     * Point 1 ---- Point 2 ---- Point 3
     *
     * Vehicle distance is calculated against
     * every segment and the minimum distance
     * is returned.
     */
    public double calculateMinimumDistance(
            UUID routeId,
            double vehicleLatitude,
            double vehicleLongitude) {

        List<RoutePointData> points =
                routePointCache.getByRouteId(routeId);

        if (points.size() < 2) {

            log.warn(
                    "Not enough route points for deviation detection: routeId={}, pointCount={}",
                    routeId,
                    points.size()
            );

            return Double.MAX_VALUE;
        }

        double minimumDistance = Double.MAX_VALUE;

        /*
         * Check every consecutive pair of route points.
         */
        for (int i = 0; i < points.size() - 1; i++) {

            RoutePointData start = points.get(i);
            RoutePointData end = points.get(i + 1);

            double distance =
                    distanceToSegment(
                            vehicleLatitude,
                            vehicleLongitude,
                            start.getLatitude(),
                            start.getLongitude(),
                            end.getLatitude(),
                            end.getLongitude()
                    );

            minimumDistance =
                    Math.min(
                            minimumDistance,
                            distance
                    );
        }

        return minimumDistance;
    }

    /**
     * Calculates the shortest distance between
     * a GPS point and a route line segment.
     *
     * The calculation uses a local equirectangular
     * approximation, which is suitable for the
     * relatively small distances involved here.
     */
    private double distanceToSegment(
            double vehicleLatitude,
            double vehicleLongitude,
            double startLatitude,
            double startLongitude,
            double endLatitude,
            double endLongitude) {

        /*
         * Approximate number of meters in one
         * degree of latitude.
         */
        double latitudeToMeters = 111_320.0;

        /*
         * Longitude distance changes with latitude.
         */
        double longitudeToMeters =
                111_320.0
                        * Math.cos(
                                Math.toRadians(vehicleLatitude)
                        );

        /*
         * Vehicle position relative to
         * segment start.
         */
        double x =
                (vehicleLongitude - startLongitude)
                        * longitudeToMeters;

        double y =
                (vehicleLatitude - startLatitude)
                        * latitudeToMeters;

        /*
         * Route segment vector.
         */
        double dx =
                (endLongitude - startLongitude)
                        * longitudeToMeters;

        double dy =
                (endLatitude - startLatitude)
                        * latitudeToMeters;

        /*
         * Squared length of route segment.
         */
        double segmentLengthSquared =
                (dx * dx) + (dy * dy);

        /*
         * Start and end points are identical.
         */
        if (segmentLengthSquared == 0.0) {

            return Math.sqrt(
                    (x * x) + (y * y)
            );
        }

        /*
         * Project vehicle position onto
         * the route segment.
         */
        double projection =
                ((x * dx) + (y * dy))
                        / segmentLengthSquared;

        /*
         * Keep projected point inside
         * the actual route segment.
         */
        projection =
                Math.max(
                        0.0,
                        Math.min(
                                1.0,
                                projection
                        )
                );

        /*
         * Coordinates of closest point
         * on the route segment.
         */
        double closestX =
                projection * dx;

        double closestY =
                projection * dy;

        /*
         * Difference between vehicle and
         * closest point on route.
         */
        double distanceX =
                x - closestX;

        double distanceY =
                y - closestY;

        /*
         * Final distance in meters.
         */
        return Math.sqrt(
                (distanceX * distanceX)
                        + (distanceY * distanceY)
        );
    }

    /**
     * Returns the configured deviation
     * threshold in meters.
     */
    public double getDeviationThresholdMeters() {
        return DEVIATION_THRESHOLD_METERS;
    }
    
    public boolean hasDeviationStarted(
            UUID vehicleId,
            UUID routeId,
            double distanceFromRoute) {

        VehicleRouteKey key =
                new VehicleRouteKey(vehicleId, routeId);

        boolean currentlyDeviated =
                distanceFromRoute > DEVIATION_THRESHOLD_METERS;

        RouteDeviationState previousState =
                routeStates.getOrDefault(
                        key,
                        RouteDeviationState.ON_ROUTE
                );

        if (currentlyDeviated) {

            if (previousState == RouteDeviationState.ON_ROUTE) {

                routeStates.put(
                        key,
                        RouteDeviationState.DEVIATED
                );

                log.warn(
                        "Vehicle deviation started: vehicleId={}, routeId={}, distance={}m, threshold={}m",
                        vehicleId,
                        routeId,
                        distanceFromRoute,
                        DEVIATION_THRESHOLD_METERS
                );

                return true;
            }

            return false;
        }

        if (previousState == RouteDeviationState.DEVIATED) {

            routeStates.put(
                    key,
                    RouteDeviationState.ON_ROUTE
            );

            log.info(
                    "Vehicle returned to route: vehicleId={}, routeId={}, distance={}m",
                    vehicleId,
                    routeId,
                    distanceFromRoute
            );
        }

        return false;
    }
}