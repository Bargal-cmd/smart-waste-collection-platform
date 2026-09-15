package com.smartwaste.route.geofence.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "route_geofence")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@IdClass(RouteGeofenceId.class)
public class RouteGeofence {

    @Id
    @Column(name = "route_id", nullable = false)
    private UUID routeId;

    @Id
    @Column(name = "geofence_id", nullable = false)
    private UUID geofenceId;
}