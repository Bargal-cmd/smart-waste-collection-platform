package com.smartwaste.common.kafka.event;

import com.smartwaste.common.kafka.enums.EventType;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AssignmentEvent {

    private UUID assignmentId;

    private UUID driverId;

    private UUID vehicleId;

    private EventType eventType;

    private LocalDateTime eventTime;
}