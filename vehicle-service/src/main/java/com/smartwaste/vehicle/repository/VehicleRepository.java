package com.smartwaste.vehicle.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.smartwaste.vehicle.entity.Vehicle;



@Repository

public interface VehicleRepository extends JpaRepository<Vehicle,UUID> {
	Vehicle findByVehicleNumber(String vehicleNumber);
	 boolean existsByVehicleNumber(String vehicleNumber);
	
	

}
