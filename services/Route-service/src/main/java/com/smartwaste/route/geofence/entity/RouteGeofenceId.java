package com.smartwaste.route.geofence.entity;

import lombok.*;

import java.io.Serializable;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class RouteGeofenceId implements Serializable {

    private UUID routeId;
    private UUID geofenceId;
}