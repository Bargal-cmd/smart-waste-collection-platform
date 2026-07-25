package com.smartwaste.vehicle.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.smartwaste.common.kafka.enums.EventType;
import com.smartwaste.common.kafka.event.VehicleEvent;
import com.smartwaste.vehicle.config.MessageProperties;
import com.smartwaste.vehicle.dto.request.VehicleRequest;
import com.smartwaste.vehicle.dto.response.VehicleResponse;
import com.smartwaste.vehicle.entity.Vehicle;
import com.smartwaste.vehicle.exception.DuplicateResourceException;
import com.smartwaste.vehicle.exception.ResourceNotFoundException;
import com.smartwaste.vehicle.kafka.producer.VehicleEventProducer;
import com.smartwaste.vehicle.mapper.VehicleMapper;
import com.smartwaste.vehicle.repository.VehicleRepository;
import com.smartwaste.vehicle.service.VehicleService;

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

    @Override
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

    @Override
    public List<VehicleResponse> getAllVehicles() {

        return vehicleRepository.findAll()
                .stream()
                .map(vehicleMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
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
}