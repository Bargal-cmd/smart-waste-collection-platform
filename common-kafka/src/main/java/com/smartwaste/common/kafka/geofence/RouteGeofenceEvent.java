package com.smartwaste.common.kafka.geofence;

import com.smartwaste.common.kafka.enums.EventType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RouteGeofenceEvent {

    private UUID routeId;

    private UUID geofenceId;

    private EventType eventType;

    private LocalDateTime eventTime;
}