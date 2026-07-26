package com.smartwaste.tracking.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smartwaste.tracking.entity.VehicleLocation;

public interface VehicleLocationRepository extends JpaRepository<VehicleLocation, UUID> {

    List<VehicleLocation> findByVehicleId(UUID vehicleId);

    Optional<VehicleLocation> findTopByVehicleIdOrderByLocationTimeDesc(UUID vehicleId);

    List<VehicleLocation> findByVehicleIdOrderByLocationTimeDesc(UUID vehicleId);
}