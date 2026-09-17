package com.smartwaste.tracking.route.detector;

import java.util.UUID;

public record VehicleRouteKey(
        UUID vehicleId,
        UUID routeId
) {
}