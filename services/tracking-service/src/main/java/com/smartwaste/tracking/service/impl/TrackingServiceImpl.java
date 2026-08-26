package com.smartwaste.tracking.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.smartwaste.common.kafka.enums.EventType;
import com.smartwaste.tracking.dto.request.CreateLocationRequest;
import com.smartwaste.tracking.dto.response.LocationResponse;
import com.smartwaste.tracking.entity.VehicleLocation;
import com.smartwaste.tracking.exception.ResourceNotFoundException;
import com.smartwaste.tracking.kafka.mapper.VehicleLocationEventMapper;
import com.smartwaste.tracking.kafka.producer.VehicleLocationEventProducer;
import com.smartwaste.tracking.mapper.VehicleLocationMapper;
import com.smartwaste.tracking.repository.VehicleLocationRepository;
import com.smartwaste.tracking.service.TrackingService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TrackingServiceImpl implements TrackingService {

    private final VehicleLocationRepository repository;
    private final VehicleLocationMapper mapper;
    private final VehicleLocationEventMapper eventMapper;
    private final VehicleLocationEventProducer producer;

    @Override
    public LocationResponse updateLocation(CreateLocationRequest request) {

        VehicleLocation entity = mapper.toEntity(request);

        entity.setLocationTime(LocalDateTime.now());
        entity.setUpdatedAt(LocalDateTime.now());

        VehicleLocation saved = repository.save(entity);

        producer.publishLocationEvent(
                eventMapper.toEvent(saved, EventType.LOCATION_UPDATED));

        return mapper.toResponse(saved);
    }

    @Override
    public LocationResponse getCurrentLocation(UUID vehicleId) {

        VehicleLocation location = repository
                .findTopByVehicleIdOrderByLocationTimeDesc(vehicleId)
                .orElseThrow(() ->
                new ResourceNotFoundException(
                        "Location not found for vehicle: " + vehicleId));
        return mapper.toResponse(location);
    }

    @Override
    public List<LocationResponse> getLocationHistory(UUID vehicleId) {

        return repository
                .findByVehicleIdOrderByLocationTimeDesc(vehicleId)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }
}