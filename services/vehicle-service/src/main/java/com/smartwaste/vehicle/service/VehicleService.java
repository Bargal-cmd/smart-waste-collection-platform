package com.smartwaste.vehicle.service;


import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.smartwaste.vehicle.entity.Vehicle;
import com.smartwaste.vehicle.repository.VehicleRepository;

@Service
public class VehicleService {
	
	
	@Autowired
	private VehicleRepository vehicleRepo;
	public Vehicle  createVihicle(Vehicle vehicle ) {
		System.out.println("calling ok");
		vehicleRepo.save(vehicle);
		return vehicle;
		
	}
	
	public Optional<Vehicle> getVihicleById(UUID id) {
		return vehicleRepo.findById(id);
	}

	public List<Vehicle> getAllVehicle(){
		
		return vehicleRepo.findAll();
	}
	public Vehicle updateVehicle(UUID id, Vehicle vehi ){
		Vehicle vihicle= vehicleRepo.findById(id).orElseThrow(() -> new RuntimeException("Vehicle not found"));
		if(vehi.getVehicleNumber()!=null) {
			vihicle.setVehicleNumber(vehi.getVehicleNumber());
		}
		if(vehi.getDriverId()!=null) {
			vihicle.setDriverId(vehi.getDriverId());
		}
		
		return vehicleRepo.save(vihicle);
	}
	public void deleteVehicle(UUID id) {
		vehicleRepo.deleteById(id);
		
	}
	

}
