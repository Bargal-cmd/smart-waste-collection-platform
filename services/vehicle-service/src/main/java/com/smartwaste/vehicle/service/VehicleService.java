package com.smartwaste.vehicle.service;

import com.smartwaste.vehicle.dto.request.VehicleRequest;
import com.smartwaste.vehicle.dto.request.VehicleStatusUpdateRequest;
import com.smartwaste.vehicle.dto.response.PageResponse;
import com.smartwaste.vehicle.dto.response.VehicleResponse;
import com.smartwaste.vehicle.enums.VehicleStatus;

import java.util.UUID;



public interface VehicleService {

    VehicleResponse createVehicle(VehicleRequest request);

    VehicleResponse getVehicleById(UUID id);

    PageResponse<VehicleResponse> getAllVehicles(int page, int size);

    VehicleResponse updateVehicle(UUID id, VehicleRequest request);

    void deleteVehicle(UUID id);
    PageResponse<VehicleResponse> getVehicles(
            int page,
            int size,
            VehicleStatus status,
            String sort);
    VehicleResponse updateVehicleStatus(
            UUID vehicleId,
            VehicleStatusUpdateRequest request);
    
}