package com.smartwaste.assignment.kafka.mapper;

import java.time.LocalDateTime;

import org.springframework.stereotype.Component;

import com.smartwaste.assignment.entity.DriverAssignment;
import com.smartwaste.common.kafka.enums.EventType;
import com.smartwaste.common.kafka.event.AssignmentEvent;


@Component
public class AssignmentEventMapper {

    public AssignmentEvent toAssignmentEvent(
            DriverAssignment assignment,
            EventType eventType) {

        return AssignmentEvent.builder()
                .assignmentId(assignment.getId())
                .driverId(assignment.getDriverId())
                .vehicleId(assignment.getVehicleId())
                .status(assignment.getStatus().name())
                .eventType(eventType)
                .eventTime(LocalDateTime.now())
                .build();
    }

}