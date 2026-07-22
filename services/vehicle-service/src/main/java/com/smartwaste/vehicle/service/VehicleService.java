package com.smartwaste.vehicle.service;

import com.smartwaste.vehicle.dto.request.VehicleRequest;
import com.smartwaste.vehicle.dto.response.VehicleResponse;

import java.util.List;
import java.util.UUID;

public interface VehicleService {

    VehicleResponse createVehicle(VehicleRequest request);

    VehicleResponse getVehicleById(UUID id);

    List<VehicleResponse> getAllVehicles();

    VehicleResponse updateVehicle(UUID id, VehicleRequest request);

    void deleteVehicle(UUID id);
}