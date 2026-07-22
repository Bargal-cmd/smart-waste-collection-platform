package com.smartwaste.vehicle.repository;

import com.smartwaste.vehicle.entity.VehicleLocation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface VehicleLocationRepository
        extends JpaRepository<VehicleLocation, UUID> {

    List<VehicleLocation> findByVehicleId(UUID vehicleId);

    Optional<VehicleLocation> findTopByVehicleIdOrderByRecordedAtDesc(UUID vehicleId);

    List<VehicleLocation> findByVehicleIdOrderByRecordedAtDesc(UUID vehicleId);

}