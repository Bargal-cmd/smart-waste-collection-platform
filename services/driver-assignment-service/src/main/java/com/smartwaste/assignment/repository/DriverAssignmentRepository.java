package com.smartwaste.assignment.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smartwaste.assignment.entity.DriverAssignment;
import com.smartwaste.assignment.enums.AssignmentStatus;

public interface DriverAssignmentRepository
        extends JpaRepository<DriverAssignment, UUID> {

    Optional<DriverAssignment> findByDriverId(UUID driverId);

    Optional<DriverAssignment> findByVehicleId(UUID vehicleId);

    List<DriverAssignment> findByStatus(
            AssignmentStatus status);

    boolean existsByDriverId(UUID driverId);

    boolean existsByVehicleId(UUID vehicleId);
}