package com.smartwaste.vehicle.service;

import com.smartwaste.vehicle.dto.request.VehicleLocationRequest;
import com.smartwaste.vehicle.dto.response.VehicleLocationResponse;

import java.util.List;
import java.util.UUID;

public interface VehicleLocationService {

    VehicleLocationResponse saveLocation(VehicleLocationRequest request);

    VehicleLocationResponse getCurrentLocation(UUID vehicleId);

    List<VehicleLocationResponse> getLocationHistory(UUID vehicleId);
}