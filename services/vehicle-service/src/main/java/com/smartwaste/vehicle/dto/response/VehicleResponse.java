package com.smartwaste.vehicle.dto.response;

import java.time.LocalDateTime;
import java.util.UUID;

import com.smartwaste.vehicle.enums.VehicleStatus;
import com.smartwaste.vehicle.enums.VehicleType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VehicleResponse {

    private UUID id;
    private String vehicleNumber;
    private VehicleType vehicleType;
    private VehicleStatus status;
    private UUID driverId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

  
}