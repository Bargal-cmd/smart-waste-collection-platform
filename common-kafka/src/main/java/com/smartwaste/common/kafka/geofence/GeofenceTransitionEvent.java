package com.smartwaste.common.kafka.geofence;

import java.time.LocalDateTime;
import java.util.UUID;

import com.smartwaste.common.kafka.enums.EventType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GeofenceTransitionEvent {
	private UUID eventId;

    private UUID vehicleId;

    private UUID geofenceId;

    private String geofenceName;

    private Double latitude;

    private Double longitude;

    private Double distance;

    private EventType eventType;

    private LocalDateTime eventTime;
}