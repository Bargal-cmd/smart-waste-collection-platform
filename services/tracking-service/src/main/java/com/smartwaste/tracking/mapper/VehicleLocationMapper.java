package com.smartwaste.tracking.mapper;

import java.time.LocalDateTime;

import org.springframework.stereotype.Component;

import com.smartwaste.tracking.dto.request.CreateLocationRequest;
import com.smartwaste.tracking.dto.response.LocationResponse;
import com.smartwaste.tracking.entity.VehicleLocation;

@Component
public class VehicleLocationMapper {

    public VehicleLocation toEntity(CreateLocationRequest request) {

        LocalDateTime now = LocalDateTime.now();

        return VehicleLocation.builder()
                .vehicleId(request.getVehicleId())
                .latitude(request.getLatitude())
                .longitude(request.getLongitude())
                .speed(request.getSpeed())
                .heading(request.getHeading())
                .locationTime(now)
                .createdAt(now)
                .updatedAt(now)
                .build();
    }

    public LocationResponse toResponse(VehicleLocation entity) {

        return LocationResponse.builder()
                .id(entity.getId())
                .vehicleId(entity.getVehicleId())
                .latitude(entity.getLatitude())
                .longitude(entity.getLongitude())
                .speed(entity.getSpeed())
                .heading(entity.getHeading())
                .locationTime(entity.getLocationTime())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}