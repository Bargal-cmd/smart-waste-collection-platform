package com.smartwaste.vehicle.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.access.prepost.PreAuthorize;

import com.smartwaste.common.kafka.enums.EventType;
import com.smartwaste.common.kafka.event.VehicleEvent;
import com.smartwaste.vehicle.config.MessageProperties;
import com.smartwaste.vehicle.dto.request.VehicleRequest;
import com.smartwaste.vehicle.dto.request.VehicleStatusUpdateRequest;
import com.smartwaste.vehicle.dto.response.PageResponse;
import com.smartwaste.vehicle.dto.response.VehicleResponse;
import com.smartwaste.vehicle.entity.Vehicle;
import com.smartwaste.vehicle.enums.VehicleStatus;
import com.smartwaste.vehicle.exception.DuplicateResourceException;
import com.smartwaste.vehicle.exception.ResourceNotFoundException;
import com.smartwaste.vehicle.kafka.producer.VehicleEventProducer;
import com.smartwaste.vehicle.mapper.VehicleMapper;
import com.smartwaste.vehicle.repository.VehicleRepository;
import com.smartwaste.vehicle.service.VehicleService;
import com.smartwaste.vehicle.service.VehicleStatusTransitionValidator;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class VehicleServiceImpl implements VehicleService {

    private static final Logger log =
            LoggerFactory.getLogger(VehicleServiceImpl.class);

    private final VehicleRepository vehicleRepository;
    private final VehicleMapper vehicleMapper;
    private final MessageProperties messageProperties;
    private final VehicleEventProducer vehicleEventProducer;
    private final VehicleStatusTransitionValidator statusTransitionValidator;
    @Override
    @PreAuthorize("hasAuthority('SCOPE_vehicle.write')")
    public VehicleResponse createVehicle(VehicleRequest request) {

        log.info("Creating vehicle with number: {}", request.getVehicleNumber());

        if (vehicleRepository.existsByVehicleNumber(request.getVehicleNumber())) {
            throw new DuplicateResourceException(
                    messageProperties.getVehicleDuplicate());
        }

        Vehicle vehicle = vehicleMapper.toEntity(request);

        Vehicle savedVehicle = vehicleRepository.save(vehicle);

        vehicleEventProducer.publish(
                buildEvent(savedVehicle, EventType.VEHICLE_CREATED));

        log.info("Vehicle created successfully. ID={}", savedVehicle.getId());

        return vehicleMapper.toResponse(savedVehicle);
    }

    @Override
    public VehicleResponse getVehicleById(UUID id) {

        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        String.format(messageProperties.getVehicleNotFound(), id)));

        return vehicleMapper.toResponse(vehicle);
    }
    @PreAuthorize("hasAuthority('SCOPE_vehicle.read')")
    @Override
    public PageResponse<VehicleResponse> getAllVehicles(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);

        Page<Vehicle> vehiclePage =
                vehicleRepository.findAll(pageable);

        List<VehicleResponse> vehicles =
                vehiclePage.getContent()
                        .stream()
                        .map(vehicleMapper::toResponse)
                        .toList();

        return new PageResponse<>(
                vehicles,
                vehiclePage.getNumber(),
                vehiclePage.getSize(),
                vehiclePage.getTotalElements(),
                vehiclePage.getTotalPages(),
                vehiclePage.isFirst(),
                vehiclePage.isLast()
        );
    }
    @Override
    @PreAuthorize("hasAuthority('SCOPE_vehicle.write')")
    public VehicleResponse updateVehicle(UUID id, VehicleRequest request) {

        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        String.format(messageProperties.getVehicleNotFound(), id)));

        vehicleMapper.updateEntity(request, vehicle);

        Vehicle updatedVehicle = vehicleRepository.save(vehicle);

        vehicleEventProducer.publish(
                buildEvent(updatedVehicle, EventType.VEHICLE_UPDATED));

        log.info("Vehicle updated successfully. ID={}", updatedVehicle.getId());

        return vehicleMapper.toResponse(updatedVehicle);
    }

    @Override
    @PreAuthorize("hasAuthority('SCOPE_vehicle.write')")
    public void deleteVehicle(UUID id) {

        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        String.format(messageProperties.getVehicleNotFound(), id)));

        vehicleRepository.delete(vehicle);

        vehicleEventProducer.publish(
                buildEvent(vehicle, EventType.VEHICLE_DELETED));

        log.info("Vehicle deleted successfully. ID={}", id);
    }

    /**
     * Build Kafka Event
     */
    private VehicleEvent buildEvent(Vehicle vehicle, EventType eventType) {

        return VehicleEvent.builder()
                .vehicleId(vehicle.getId())
                .vehicleNumber(vehicle.getVehicleNumber())
                .vehicleType(vehicle.getVehicleType().name())
                .vehicleStatus(vehicle.getStatus().name())
                .driverId(vehicle.getDriverId())
                .eventType(eventType)
                .eventTime(LocalDateTime.now())
                .build();
    }
    @PreAuthorize("hasAuthority('SCOPE_vehicle.read')")
@Override
public PageResponse<VehicleResponse> getVehicles(
        int page,
        int size,
        VehicleStatus status,
        String sort) {

    String[] sortParams = sort.split(",");

    String sortField = sortParams[0];

    Sort.Direction direction =
            sortParams.length > 1
                    ? Sort.Direction.fromString(sortParams[1])
                    : Sort.Direction.ASC;

    Pageable pageable = PageRequest.of(
            page,
            size,
            Sort.by(direction, sortField)
    );

    Page<Vehicle> vehiclePage;

    if (status != null) {
        vehiclePage =
                vehicleRepository.findByStatus(status, pageable);
    } else {
        vehiclePage =
                vehicleRepository.findAll(pageable);
    }

    List<VehicleResponse> vehicles =
            vehiclePage.getContent()
                    .stream()
                    .map(vehicleMapper::toResponse)
                    .toList();

    return new PageResponse<>(
            vehicles,
            vehiclePage.getNumber(),
            vehiclePage.getSize(),
            vehiclePage.getTotalElements(),
            vehiclePage.getTotalPages(),
            vehiclePage.isFirst(),
            vehiclePage.isLast()
    );
}


    @PreAuthorize("hasAuthority('SCOPE_vehicle.write')")
@Override
public VehicleResponse updateVehicleStatus( UUID vehicleId, VehicleStatusUpdateRequest request) {

    log.info(
            "Updating vehicle status. vehicleId={}, newStatus={}",
            vehicleId,
            request.getStatus()
    );

    Vehicle vehicle = vehicleRepository.findById(vehicleId)
            .orElseThrow(() ->
                    new ResourceNotFoundException(
                            messageProperties.getVehicleNotFound()
                    )
            );

    VehicleStatus oldStatus = vehicle.getStatus();
    VehicleStatus newStatus = request.getStatus();

    statusTransitionValidator.validate(
            oldStatus,
            newStatus
    );

    vehicle.setStatus(newStatus);

    Vehicle savedVehicle = vehicleRepository.save(vehicle);

    vehicleEventProducer.publish(
            buildEvent(
                    savedVehicle,
                    EventType.VEHICLE_STATUS_CHANGED
            )
    );

    log.info(
            "Vehicle status updated successfully. id={}, oldStatus={}, newStatus={}",
            vehicleId,
            oldStatus,
            newStatus
    );

    return vehicleMapper.toResponse(savedVehicle);
}
}