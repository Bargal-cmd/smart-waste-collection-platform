package com.smartwaste.vehicle.mapper;



import org.springframework.stereotype.Component;

import com.smartwaste.vehicle.dto.request.VehicleRequest;
import com.smartwaste.vehicle.dto.response.VehicleResponse;
import com.smartwaste.vehicle.entity.Vehicle;


@Component
public class VehicleMapper {

    // Request DTO -> Entity
    public Vehicle toEntity(VehicleRequest request) {

        Vehicle vehicle = new Vehicle();

        vehicle.setVehicleNumber(request.getVehicleNumber());
        vehicle.setVehicleType(request.getVehicleType());
        vehicle.setStatus(request.getStatus());
        vehicle.setDriverId(request.getDriverId());

        return vehicle;
    }

    // Entity -> Response DTO
    public VehicleResponse toResponse(Vehicle vehicle) {

        VehicleResponse response = new VehicleResponse();

        response.setId(vehicle.getId());
        response.setVehicleNumber(vehicle.getVehicleNumber());
        response.setVehicleType(vehicle.getVehicleType());
        response.setStatus(vehicle.getStatus());
        response.setDriverId(vehicle.getDriverId());
        response.setCreatedAt(vehicle.getCreatedAt());
        response.setUpdatedAt(vehicle.getUpdatedAt());

        return response;
    }

    // Update Existing Entity
    public void updateEntity(VehicleRequest request, Vehicle vehicle) {

        vehicle.setVehicleNumber(request.getVehicleNumber());
        vehicle.setVehicleType(request.getVehicleType());
        vehicle.setStatus(request.getStatus());
        vehicle.setDriverId(request.getDriverId());
    }
}