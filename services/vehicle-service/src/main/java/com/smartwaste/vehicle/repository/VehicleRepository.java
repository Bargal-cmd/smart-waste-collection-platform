package com.smartwaste.vehicle.repository;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.smartwaste.vehicle.entity.Vehicle;
import com.smartwaste.vehicle.enums.VehicleStatus;



@Repository

public interface VehicleRepository extends JpaRepository<Vehicle,UUID> {
	Vehicle findByVehicleNumber(String vehicleNumber);
	 boolean existsByVehicleNumber(String vehicleNumber);
	 Page<Vehicle> findAll(Pageable pageable);

	 Page<Vehicle> findByStatus(
	         VehicleStatus status,
	         Pageable pageable);
	
	

}
