package com.smartwaste.tracking.route.repository;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.smartwaste.tracking.route.entity.VehicleRouteHistory;

public interface VehicleRouteHistoryRepository
        extends JpaRepository<VehicleRouteHistory, UUID> {

	Page<VehicleRouteHistory> findByVehicleIdOrderByRecordedAtAsc(
	        UUID vehicleId,
	        Pageable pageable
	);

	Page<VehicleRouteHistory> findByRouteIdOrderByRecordedAtAsc(
	        UUID routeId,
	        Pageable pageable
	);

	Page<VehicleRouteHistory> findByVehicleIdAndRecordedAtBetweenOrderByRecordedAtAsc(
	        UUID vehicleId,
	        LocalDateTime start,
	        LocalDateTime end,
	        Pageable pageable
	);
}