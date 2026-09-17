package com.smartwaste.notification.service;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.smartwaste.common.kafka.event.AssignmentEvent;
import com.smartwaste.common.kafka.event.DriverEvent;
import com.smartwaste.common.kafka.event.RouteDeviationEvent;
import com.smartwaste.common.kafka.event.RouteEvent;
import com.smartwaste.common.kafka.event.VehicleEvent;
import com.smartwaste.common.kafka.event.VehicleLocationEvent;
import com.smartwaste.notification.entity.Notification;
import com.smartwaste.notification.entity.ProcessedKafkaEvent;
import com.smartwaste.notification.enums.NotificationStatus;
import com.smartwaste.notification.enums.NotificationType;
import com.smartwaste.notification.repository.NotificationRepository;
import com.smartwaste.notification.repository.ProcessedKafkaEventRepository;
import com.smartwaste.common.kafka.geofence.GeofenceTransitionEvent;
import com.smartwaste.common.kafka.enums.EventType;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class NotificationEventService {

    private final NotificationRepository notificationRepository;
    private final ProcessedKafkaEventRepository processedEventRepository;

    @Transactional
    public void processVehicleLocationEvent(
            VehicleLocationEvent event) {

        UUID eventId = event.getEventId();

        if (eventId == null) {
            throw new IllegalArgumentException(
                    "Vehicle location eventId must not be null");
        }

        if (processedEventRepository.existsByEventId(eventId)) {

            log.info(
                    "Duplicate Kafka event ignored: eventId={}, vehicleId={}",
                    eventId,
                    event.getVehicleId()
            );

            return;
        }

        Notification notification = Notification.builder()
                .title("Vehicle Location Updated")
                .message(
                        "Vehicle "
                        + event.getVehicleId()
                        + " location updated."
                )
                .type(NotificationType.VEHICLE)
                .status(NotificationStatus.UNREAD)
                .createdAt(LocalDateTime.now())
                .build();

        notificationRepository.save(notification);

        try {

            processedEventRepository.saveAndFlush(
                    ProcessedKafkaEvent.builder()
                            .eventId(eventId)
                            .processedAt(LocalDateTime.now())
                            .build()
            );

        } catch (DataIntegrityViolationException ex) {

            log.info(
                    "Duplicate Kafka event detected by database constraint: " +
                    "eventId={}, vehicleId={}",
                    eventId,
                    event.getVehicleId()
            );

            throw ex;
        }

        log.info(
                "Vehicle location event processed successfully: " +
                "eventId={}, vehicleId={}",
                eventId,
                event.getVehicleId()
        );
    }

    @Transactional
    public void processDriverEvent(DriverEvent event) {

        Notification notification = Notification.builder()
                .title("Driver Updated")
                .message(
                        "Driver "
                        + event.getFirstName()
                        + " "
                        + event.getLastName()
                        + " status: "
                        + event.getStatus()
                )
                .type(NotificationType.DRIVER)
                .status(NotificationStatus.UNREAD)
                .createdAt(LocalDateTime.now())
                .build();

        notificationRepository.save(notification);

        log.info(
                "Driver event processed successfully: driverId={}, eventType={}",
                event.getDriverId(),
                event.getEventType()
        );
    }

    @Transactional
    public void processVehicleEvent(VehicleEvent event) {

        Notification notification = Notification.builder()
                .title("Vehicle Updated")
                .message(
                        "Vehicle "
                        + event.getVehicleNumber()
                        + " status: "
                        + event.getVehicleStatus()
                )
                .type(NotificationType.VEHICLE)
                .status(NotificationStatus.UNREAD)
                .createdAt(LocalDateTime.now())
                .build();

        notificationRepository.save(notification);

        log.info(
                "Vehicle event processed successfully: vehicleId={}, eventType={}",
                event.getVehicleId(),
                event.getEventType()
        );
    }

    @Transactional
    public void processAssignmentEvent(AssignmentEvent event) {

        Notification notification = Notification.builder()
                .title("Vehicle Assignment Updated")
                .message(
                        "Vehicle "
                        + event.getVehicleId()
                        + " assignment status: "
                        + event.getStatus()
                )
                .type(NotificationType.ASSIGNMENT)
                .status(NotificationStatus.UNREAD)
                .createdAt(LocalDateTime.now())
                .build();

        notificationRepository.save(notification);

        log.info(
                "Assignment event processed successfully: " +
                "assignmentId={}, eventType={}",
                event.getAssignmentId(),
                event.getEventType()
        );
    }
    @Transactional
    public void processRouteEvent(RouteEvent event) {

        Notification notification = Notification.builder()
                .title("Route Updated")
                .message(
                        "Route "
                        + event.getRouteName()
                        + " status: "
                        + event.getStatus()
                )
                .type(NotificationType.ROUTE)
                .status(NotificationStatus.UNREAD)
                .createdAt(LocalDateTime.now())
                .build();

        notificationRepository.save(notification);

        log.info(
                "Route event processed successfully: routeId={}, eventType={}",
                event.getRouteId(),
                event.getEventType()
        );
    }
@Transactional
public void processGeofenceTransitionEvent(
        GeofenceTransitionEvent event) {

    UUID eventId = event.getEventId();

    if (eventId == null) {
        throw new IllegalArgumentException(
                "Geofence transition eventId must not be null");
    }

    if (processedEventRepository.existsByEventId(eventId)) {

        log.info(
                "Duplicate Geofence Kafka event ignored: " +
                "eventId={}, vehicleId={}, eventType={}",
                eventId,
                event.getVehicleId(),
                event.getEventType()
        );

        return;
    }

    Notification notification;

    if (event.getEventType() == EventType.GEOFENCE_ENTERED) {

        notification = Notification.builder()
                .title("Vehicle Entered Geofence")
                .message(
                        "Vehicle "
                        + event.getVehicleId()
                        + " entered geofence "
                        + event.getGeofenceName()
                        + "."
                )
                .type(NotificationType.VEHICLE)
                .status(NotificationStatus.UNREAD)
                .createdAt(LocalDateTime.now())
                .build();

    } else if (event.getEventType() == EventType.GEOFENCE_EXITED) {

        notification = Notification.builder()
                .title("Vehicle Exited Geofence")
                .message(
                        "Vehicle "
                        + event.getVehicleId()
                        + " exited geofence "
                        + event.getGeofenceName()
                        + "."
                )
                .type(NotificationType.VEHICLE)
                .status(NotificationStatus.UNREAD)
                .createdAt(LocalDateTime.now())
                .build();

    } else {

        log.warn(
                "Unsupported Geofence transition event: eventType={}",
                event.getEventType()
        );

        return;
    }

    notificationRepository.save(notification);

    try {

        processedEventRepository.saveAndFlush(
                ProcessedKafkaEvent.builder()
                        .eventId(eventId)
                        .processedAt(LocalDateTime.now())
                        .build()
        );

    } catch (DataIntegrityViolationException ex) {

        log.info(
                "Duplicate Geofence Kafka event detected by " +
                "database constraint: eventId={}, vehicleId={}",
                eventId,
                event.getVehicleId()
        );

        throw ex;
    }

    log.info(
            "Geofence transition notification created: " +
            "eventId={}, vehicleId={}, geofenceId={}, eventType={}",
            eventId,
            event.getVehicleId(),
            event.getGeofenceId(),
            event.getEventType()
    );
}
@Transactional
public void processRouteDeviationEvent(RouteDeviationEvent event) {

    UUID eventId = event.getEventId();

    if (eventId == null) {
        throw new IllegalArgumentException(
                "Route deviation eventId must not be null");
    }

    if (processedEventRepository.existsByEventId(eventId)) {

        log.info(
                "Duplicate Route Deviation Kafka event ignored: " +
                "eventId={}, vehicleId={}, routeId={}",
                eventId,
                event.getVehicleId(),
                event.getRouteId()
        );

        return;
    }

    Notification notification = Notification.builder()
            .title("Route Deviation Detected")
            .message(
                    "Vehicle "
                    + event.getVehicleId()
                    + " deviated from route "
                    + event.getRouteId()
                    + " by "
                    + String.format("%.2f", event.getDistanceFromRoute())
                    + " meters."
            )
            .type(NotificationType.ROUTE)
            .status(NotificationStatus.UNREAD)
            .createdAt(LocalDateTime.now())
            .build();

    notificationRepository.save(notification);

    try {

        processedEventRepository.saveAndFlush(
                ProcessedKafkaEvent.builder()
                        .eventId(eventId)
                        .processedAt(LocalDateTime.now())
                        .build()
        );

    } catch (DataIntegrityViolationException ex) {

        log.info(
                "Duplicate Route Deviation Kafka event detected by " +
                "database constraint: eventId={}, vehicleId={}, routeId={}",
                eventId,
                event.getVehicleId(),
                event.getRouteId()
        );

        throw ex;
    }

    log.info(
            "Route deviation notification created: " +
            "eventId={}, vehicleId={}, routeId={}, distanceFromRoute={}m",
            eventId,
            event.getVehicleId(),
            event.getRouteId(),
            event.getDistanceFromRoute()
    );
}
}