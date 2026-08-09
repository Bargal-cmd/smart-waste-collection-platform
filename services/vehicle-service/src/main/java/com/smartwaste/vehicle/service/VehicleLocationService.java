package com.smartwaste.vehicle.service;

import com.smartwaste.vehicle.dto.request.VehicleLocationRequest;
import com.smartwaste.vehicle.dto.response.PageResponse;
import com.smartwaste.vehicle.dto.response.VehicleLocationResponse;

import java.util.UUID;


	public interface VehicleLocationService {

	    VehicleLocationResponse saveLocation(
	            VehicleLocationRequest request
	    );

	    PageResponse<VehicleLocationResponse> getVehicleLocations(
	            UUID vehicleId,
	            int page,
	            int size
	    );

	    VehicleLocationResponse getLatestLocation(
	            UUID vehicleId
	    );
	}
