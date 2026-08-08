package com.smartwaste.vehicle.service.impl;

import com.smartwaste.vehicle.dto.request.VehicleLocationRequest;
import com.smartwaste.vehicle.dto.response.VehicleLocationResponse;
import com.smartwaste.vehicle.entity.VehicleLocation;

import com.smartwaste.vehicle.exception.ResourceNotFoundException;
import com.smartwaste.vehicle.kafka.producer.VehicleLocationProducer;
import com.smartwaste.vehicle.mapper.VehicleLocationMapper;
import com.smartwaste.vehicle.repository.VehicleLocationRepository;
import com.smartwaste.vehicle.repository.VehicleRepository;
import com.smartwaste.vehicle.service.VehicleLocationService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import com.smartwaste.common.kafka.enums.EventType;
import com.smartwaste.common.kafka.event.VehicleLocationEvent;


@Service
@RequiredArgsConstructor
public class VehicleLocationServiceImpl implements VehicleLocationService {

    private final VehicleLocationRepository vehicleLocationRepository;
    private final VehicleLocationMapper vehicleLocationMapper;
    private final VehicleLocationProducer vehicleLocationProducer;
    private final VehicleRepository vehicleRepository;

    @Override
    @Transactional
    public VehicleLocationResponse saveLocation(VehicleLocationRequest request) {

        validateVehicleExists(request.getVehicleId());

        // Convert Request -> Entity
        VehicleLocation entity = vehicleLocationMapper.toEntity(request);

        // Save in Database
        VehicleLocation savedEntity = vehicleLocationRepository.save(entity);

        // Create Kafka Event
    
        VehicleLocationEvent event = VehicleLocationEvent.builder()
                .vehicleId(savedEntity.getVehicleId())
                .latitude(savedEntity.getLatitude())
                .longitude(savedEntity.getLongitude())
                .speed(savedEntity.getSpeed())
                .heading(savedEntity.getHeading())
                .eventType(EventType.LOCATION_UPDATED)
                .eventTime(savedEntity.getRecordedAt())
                .build();
        vehicleLocationProducer.publish(event);
        // Return Response
        return vehicleLocationMapper.toResponse(savedEntity);
    }

    @Override
    public VehicleLocationResponse getCurrentLocation(UUID vehicleId) {

        VehicleLocation entity = vehicleLocationRepository
                .findTopByVehicleIdOrderByRecordedAtDesc(vehicleId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Location not found for vehicle id: " + vehicleId));

        return vehicleLocationMapper.toResponse(entity);
    }

    @Override
    public List<VehicleLocationResponse> getLocationHistory(UUID vehicleId) {

        return vehicleLocationRepository
                .findByVehicleIdOrderByRecordedAtDesc(vehicleId)
                .stream()
                .map(vehicleLocationMapper::toResponse)
                .collect(Collectors.toList());
    }

    private void validateVehicleExists(UUID vehicleId) {

        if (!vehicleRepository.existsById(vehicleId)) {
            throw new ResourceNotFoundException(
                    "Vehicle not found with id: " + vehicleId);
        }
    }
}