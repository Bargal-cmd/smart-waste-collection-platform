package com.smartwaste.route.geofence.repository;

import com.smartwaste.route.geofence.entity.Geofence;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface GeofenceRepository extends JpaRepository<Geofence, UUID> {
}