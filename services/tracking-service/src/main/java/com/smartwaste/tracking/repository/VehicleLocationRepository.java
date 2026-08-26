package com.smartwaste.tracking.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.smartwaste.tracking.entity.VehicleLocation;

public interface VehicleLocationRepository
        extends JpaRepository<VehicleLocation, UUID> {

    Page<VehicleLocation> findByVehicleId(
            UUID vehicleId,
            Pageable pageable);

    Optional<VehicleLocation> findTopByVehicleIdOrderByLocationTimeDesc(
            UUID vehicleId);
}