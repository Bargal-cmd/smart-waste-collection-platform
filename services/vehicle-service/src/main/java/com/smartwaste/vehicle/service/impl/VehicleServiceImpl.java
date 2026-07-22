package com.smartwaste.vehicle.service.impl;

import com.smartwaste.vehicle.config.MessageProperties;
import com.smartwaste.vehicle.dto.request.VehicleRequest;
import com.smartwaste.vehicle.dto.response.VehicleResponse;
import com.smartwaste.vehicle.entity.Vehicle;
import com.smartwaste.vehicle.exception.DuplicateResourceException;
import com.smartwaste.vehicle.exception.ResourceNotFoundException;
import com.smartwaste.vehicle.mapper.VehicleMapper;
import com.smartwaste.vehicle.repository.VehicleRepository;
import com.smartwaste.vehicle.service.VehicleService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class VehicleServiceImpl implements VehicleService {

    private static final Logger log =
            LoggerFactory.getLogger(VehicleServiceImpl.class);

    private final VehicleRepository vehicleRepository;
    private final VehicleMapper vehicleMapper;
    private final MessageProperties messageProperties;

    public VehicleServiceImpl(VehicleRepository vehicleRepository,
                              VehicleMapper vehicleMapper,
                              MessageProperties messageProperties) {
        this.vehicleRepository = vehicleRepository;
        this.vehicleMapper = vehicleMapper;
        this.messageProperties = messageProperties;
    }

    @Override
    public VehicleResponse createVehicle(VehicleRequest request) {

        log.info("Creating vehicle with number: {}", request.getVehicleNumber());

        if (vehicleRepository.existsByVehicleNumber(request.getVehicleNumber())) {

            log.warn("Duplicate vehicle number: {}", request.getVehicleNumber());

            throw new DuplicateResourceException(
                    messageProperties.getVehicleDuplicate());
        }

        Vehicle vehicle = vehicleMapper.toEntity(request);

        Vehicle saved = vehicleRepository.save(vehicle);

        log.info("Vehicle created successfully. ID: {}", saved.getId());

        return vehicleMapper.toResponse(saved);
    }

    @Override
    public VehicleResponse getVehicleById(UUID id) {

        log.info("Fetching vehicle with ID: {}", id);

        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Vehicle not found. ID: {}", id);
                    return new ResourceNotFoundException(
                            String.format(messageProperties.getVehicleNotFound(), id));
                });

        log.info("Vehicle retrieved successfully. ID: {}", id);

        return vehicleMapper.toResponse(vehicle);
    }

    @Override
    public List<VehicleResponse> getAllVehicles() {

        log.info("Fetching all vehicles");

        List<VehicleResponse> vehicles = vehicleRepository.findAll()
                .stream()
                .map(vehicleMapper::toResponse)
                .collect(Collectors.toList());

        log.info("Total vehicles fetched: {}", vehicles.size());

        return vehicles;
    }

    @Override
    public VehicleResponse updateVehicle(UUID id, VehicleRequest request) {

        log.info("Updating vehicle. ID: {}", id);

        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Vehicle not found for update. ID: {}", id);
                    return new ResourceNotFoundException(
                            String.format(messageProperties.getVehicleNotFound(), id));
                });

        vehicleMapper.updateEntity(request, vehicle);

        Vehicle updatedVehicle = vehicleRepository.save(vehicle);

        log.info("Vehicle updated successfully. ID: {}", id);

        return vehicleMapper.toResponse(updatedVehicle);
    }

    @Override
    public void deleteVehicle(UUID id) {

        log.info("Deleting vehicle. ID: {}", id);

        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Vehicle not found for deletion. ID: {}", id);
                    return new ResourceNotFoundException(
                            String.format(messageProperties.getVehicleNotFound(), id));
                });

        vehicleRepository.delete(vehicle);

        log.info("Vehicle deleted successfully. ID: {}", id);
    }
}