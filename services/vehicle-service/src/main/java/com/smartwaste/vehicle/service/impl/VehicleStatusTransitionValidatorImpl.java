package com.smartwaste.vehicle.service.impl;

import org.springframework.stereotype.Component;

import com.smartwaste.vehicle.enums.VehicleStatus;
import com.smartwaste.vehicle.exception.InvalidVehicleStatusTransitionException;
import com.smartwaste.vehicle.service.VehicleStatusTransitionValidator;

@Component
public class VehicleStatusTransitionValidatorImpl
        implements VehicleStatusTransitionValidator {

    @Override
    public void validate(
            VehicleStatus currentStatus,
            VehicleStatus newStatus) {

        if (currentStatus == newStatus) {
            throw new InvalidVehicleStatusTransitionException(
                    "Vehicle already has status " + newStatus
            );
        }

        boolean valid = switch (currentStatus) {

            case AVAILABLE ->
                    newStatus == VehicleStatus.ON_ROUTE
                    || newStatus == VehicleStatus.MAINTENANCE
                    || newStatus == VehicleStatus.INACTIVE;

            case ON_ROUTE ->
                    newStatus == VehicleStatus.AVAILABLE;

            case MAINTENANCE ->
                    newStatus == VehicleStatus.AVAILABLE
                    || newStatus == VehicleStatus.INACTIVE;

            case INACTIVE ->
                    newStatus == VehicleStatus.AVAILABLE;

            default -> false;
        };

        if (!valid) {
            throw new InvalidVehicleStatusTransitionException(
                    "Invalid vehicle status transition: "
                    + currentStatus + " -> " + newStatus
            );
        }
    }


}