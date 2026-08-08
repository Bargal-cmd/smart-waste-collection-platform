package com.smartwaste.vehicle.service;

import com.smartwaste.vehicle.enums.VehicleStatus;

public interface VehicleStatusTransitionValidator {

    void validate(
            VehicleStatus currentStatus,
            VehicleStatus newStatus);
}