package com.smartwaste.vehicle.repository;

import com.smartwaste.vehicle.entity.VehicleLocation;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface VehicleLocationRepository
        extends JpaRepository<VehicleLocation, UUID> {

    Page<VehicleLocation> findByVehicleIdOrderByRecordedAtDesc(
            UUID vehicleId,
            Pageable pageable
    );

    Optional<VehicleLocation> findTopByVehicleIdOrderByRecordedAtDesc(
            UUID vehicleId
    );
}