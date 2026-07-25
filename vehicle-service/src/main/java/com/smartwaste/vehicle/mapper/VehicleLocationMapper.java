package com.smartwaste.vehicle.mapper;

import com.smartwaste.vehicle.dto.request.VehicleLocationRequest;
import com.smartwaste.vehicle.dto.response.VehicleLocationResponse;
import com.smartwaste.vehicle.entity.VehicleLocation;
import org.springframework.stereotype.Component;

@Component
public class VehicleLocationMapper {

    // Request DTO -> Entity
    public VehicleLocation toEntity(VehicleLocationRequest request) {

        return VehicleLocation.builder()
                .vehicleId(request.getVehicleId())
                .latitude(request.getLatitude())
                .longitude(request.getLongitude())
                .speed(request.getSpeed())
                .heading(request.getHeading())
                .build();
    }

    // Entity -> Response DTO
    public VehicleLocationResponse toResponse(VehicleLocation entity) {

        return VehicleLocationResponse.builder()
                .id(entity.getId())
                .vehicleId(entity.getVehicleId())
                .latitude(entity.getLatitude())
                .longitude(entity.getLongitude())
                .speed(entity.getSpeed())
                .heading(entity.getHeading())
                .recordedAt(entity.getRecordedAt())
                .build();
    }

    // Update existing Entity
    public void updateEntity(VehicleLocationRequest request, VehicleLocation entity) {

        entity.setVehicleId(request.getVehicleId());
        entity.setLatitude(request.getLatitude());
        entity.setLongitude(request.getLongitude());
        entity.setSpeed(request.getSpeed());
        entity.setHeading(request.getHeading());
    }
}