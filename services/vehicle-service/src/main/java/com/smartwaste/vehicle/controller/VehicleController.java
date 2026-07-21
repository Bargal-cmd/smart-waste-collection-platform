package com.smartwaste.vehicle.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;

import com.smartwaste.vehicle.entity.Vehicle;

import com.smartwaste.vehicle.service.VehicleService;

import org.springframework.web.bind.annotation.RequestBody;

@RestController
public class VehicleController {



 
	@Autowired
    private	VehicleService vehiService;



	@PostMapping("/vehicles")
	public ResponseEntity<Vehicle> createVehicle(@RequestBody Vehicle vehicle) {

	    System.out.println("Vehicle = " + vehicle);
	    System.out.println("Vehicle Number = " + vehicle.getVehicleNumber());
	    System.out.println("Vehicle Type = " + vehicle.getVehicleType());
	    System.out.println("Status = " + vehicle.getStatus());

	    Vehicle savedVehicle = vehiService.createVihicle(vehicle);

	    return ResponseEntity.status(HttpStatus.CREATED).body(savedVehicle);
	}
    @GetMapping("/vehicles")
    public ResponseEntity<List<Vehicle>> getAllvehicle(){
    	return new ResponseEntity<List<Vehicle>>( vehiService.getAllVehicle(),HttpStatus.OK);
    }
    @PutMapping("/vehicle/{id}")
    public ResponseEntity<Vehicle> updateVehicleById( @PathVariable UUID id,@RequestBody Vehicle vehi){
    	return new ResponseEntity<Vehicle>(vehiService.updateVehicle(id, vehi),HttpStatus.ACCEPTED);
    	
    }
    @DeleteMapping("/vehicle/{id}")
    public ResponseEntity<String> deleteVehicle(@PathVariable UUID id){
    	if(vehiService.getVihicleById(id)==null) {
    		return new ResponseEntity<String>( "Not exists",HttpStatus.NOT_FOUND);
    	}
    	vehiService.deleteVehicle(id);
    	return new ResponseEntity<String>(HttpStatus.OK);
    }

}
