package com.smartwaste.vehicle.service.impl;

import com.smartwaste.common.kafka.enums.EventType;
import com.smartwaste.common.kafka.event.VehicleLocationEvent;
import com.smartwaste.vehicle.dto.request.VehicleLocationRequest;
import com.smartwaste.vehicle.dto.response.PageResponse;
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
import lombok.extern.slf4j.Slf4j;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@Slf4j
@RequiredArgsConstructor
public class VehicleLocationServiceImpl implements VehicleLocationService {

    private final VehicleLocationRepository vehicleLocationRepository;
    private final VehicleLocationMapper vehicleLocationMapper;
    private final VehicleLocationProducer vehicleLocationProducer;
    private final VehicleRepository vehicleRepository;

    @Override
    @Transactional
    @PreAuthorize("hasAuthority('SCOPE_vehicle.write')")
    public VehicleLocationResponse saveLocation(
            VehicleLocationRequest request) {

        log.info(
                "Saving vehicle location. vehicleId={}",
                request.getVehicleId()
        );

        validateVehicleExists(request.getVehicleId());

        VehicleLocation entity =
                vehicleLocationMapper.toEntity(request);

        VehicleLocation savedEntity =
                vehicleLocationRepository.save(entity);

        VehicleLocationEvent event =
                VehicleLocationEvent.builder()
                        .eventId(UUID.randomUUID())
                        .vehicleId(savedEntity.getVehicleId())
                        .latitude(savedEntity.getLatitude())
                        .longitude(savedEntity.getLongitude())
                        .speed(savedEntity.getSpeed())
                        .heading(savedEntity.getHeading())
                        .eventType(EventType.LOCATION_UPDATED)
                        .eventTime(savedEntity.getRecordedAt())
                        .build();

        vehicleLocationProducer.publish(event);

        log.info(
                "Vehicle location saved successfully. vehicleId={}",
                savedEntity.getVehicleId()
        );

        return vehicleLocationMapper.toResponse(savedEntity);
    }
    @PreAuthorize("hasAuthority('SCOPE_vehicle.read')")
    @Override
    public PageResponse<VehicleLocationResponse> getVehicleLocations(
            UUID vehicleId,
            int page,
            int size) {

        log.info(
                "Fetching vehicle location history. vehicleId={}, page={}, size={}",
                vehicleId,
                page,
                size
        );

        // Important: distinguish non-existent vehicle
        // from an existing vehicle with no locations.
        validateVehicleExists(vehicleId);

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(
                        Sort.Direction.DESC,
                        "recordedAt"
                )
        );

        Page<VehicleLocation> locationPage =
                vehicleLocationRepository
                        .findByVehicleIdOrderByRecordedAtDesc(
                                vehicleId,
                                pageable
                        );

        List<VehicleLocationResponse> locations =
                locationPage.getContent()
                        .stream()
                        .map(vehicleLocationMapper::toResponse)
                        .toList();

        return new PageResponse<>(
                locations,
                locationPage.getNumber(),
                locationPage.getSize(),
                locationPage.getTotalElements(),
                locationPage.getTotalPages(),
                locationPage.isFirst(),
                locationPage.isLast()
        );
    }
    @PreAuthorize("hasAuthority('SCOPE_vehicle.read')")
    @Override
    public VehicleLocationResponse getLatestLocation(
            UUID vehicleId) {

        log.info(
                "Fetching latest vehicle location. vehicleId={}",
                vehicleId
        );

        validateVehicleExists(vehicleId);

        VehicleLocation location =
                vehicleLocationRepository
                        .findTopByVehicleIdOrderByRecordedAtDesc(
                                vehicleId
                        )
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "No location found for vehicle: "
                                                + vehicleId
                                )
                        );

        return vehicleLocationMapper.toResponse(location);
    }

    private void validateVehicleExists(UUID vehicleId) {

        if (!vehicleRepository.existsById(vehicleId)) {

            throw new ResourceNotFoundException(
                    "Vehicle not found with id: " + vehicleId
            );
        }
    }
}