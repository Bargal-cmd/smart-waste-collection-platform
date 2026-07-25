package com.smartwaste.notification.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.smartwaste.common.kafka.event.AssignmentEvent;
import com.smartwaste.common.kafka.event.DriverEvent;
import com.smartwaste.common.kafka.event.VehicleEvent;
import com.smartwaste.notification.dto.NotificationRequest;
import com.smartwaste.notification.dto.NotificationResponse;
import com.smartwaste.notification.entity.Notification;
import com.smartwaste.notification.enums.NotificationStatus;
import com.smartwaste.notification.enums.NotificationType;
import com.smartwaste.notification.exception.ResourceNotFoundException;
import com.smartwaste.notification.mapper.NotificationMapper;
import com.smartwaste.notification.repository.NotificationRepository;
import com.smartwaste.notification.service.NotificationService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository repository;
    private final NotificationMapper mapper;

    // ==============================
    // REST APIs
    // ==============================

    @Override
    public NotificationResponse createNotification(NotificationRequest request) {

        Notification notification = mapper.toEntity(request);

        Notification saved = repository.save(notification);

        log.info("Notification created: {}", saved.getId());

        return mapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<NotificationResponse> getAllNotifications() {

        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public NotificationResponse getNotificationById(UUID id) {

        Notification notification = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Notification not found with id: " + id));

        return mapper.toResponse(notification);
    }

    @Override
    @Transactional(readOnly = true)
    public List<NotificationResponse> getNotificationsByRecipient(UUID recipientId) {

        return repository.findByRecipientId(recipientId)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<NotificationResponse> getUnreadNotifications() {

        return repository.findByStatus(NotificationStatus.UNREAD)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public NotificationResponse markAsRead(UUID id) {

        Notification notification = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Notification not found with id: " + id));

        notification.setStatus(NotificationStatus.READ);
        notification.setReadAt(LocalDateTime.now());

        Notification updated = repository.save(notification);

        return mapper.toResponse(updated);
    }

    @Override
    public void deleteNotification(UUID id) {

        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "Notification not found with id: " + id);
        }

        repository.deleteById(id);
    }

    // ==============================
    // Kafka Event Handlers
    // ==============================
@Override
public void handleDriverEvent(DriverEvent event) {

    String message = switch (event.getEventType()) {

        case DRIVER_CREATED ->
                "Driver " + event.getFirstName() + " " + event.getLastName() + " has been registered.";

        case DRIVER_UPDATED ->
                "Driver " + event.getFirstName() + " " + event.getLastName() + " details updated.";

        case DRIVER_DELETED ->
                "Driver " + event.getFirstName() + " " + event.getLastName() + " has been removed.";

        case LICENSE_UPDATED ->
                "Driver " + event.getFirstName() + " license updated.";

        default ->
                "Driver event received.";
    };

    createKafkaNotification(
            "Driver Notification",
            message,
            NotificationType.DRIVER,
            event.getDriverId());
}
@Override
public void handleVehicleEvent(VehicleEvent event) {

    String message = switch (event.getEventType()) {

        case VEHICLE_CREATED ->
                "Vehicle " + event.getVehicleNumber() + " has been registered.";

        case VEHICLE_UPDATED ->
                "Vehicle " + event.getVehicleNumber() + " updated.";

        case VEHICLE_STATUS_CHANGED ->
                "Vehicle " + event.getVehicleNumber()
                        + " status changed to "
                        + event.getVehicleStatus();

        case VEHICLE_DELETED ->
                "Vehicle " + event.getVehicleNumber() + " removed.";

        default ->
                "Vehicle event received.";
    };

    createKafkaNotification(
            "Vehicle Notification",
            message,
            NotificationType.VEHICLE,
            event.getDriverId());
}
  @Override
public void handleAssignmentEvent(AssignmentEvent event) {

    String message = switch (event.getEventType()) {

        case ASSIGNED ->
                "Vehicle assigned successfully.";

        case UNASSIGNED ->
                "Vehicle assignment removed.";

        default ->
                "Assignment event received.";
    };

    createKafkaNotification(
            "Assignment Notification",
            message,
            NotificationType.ASSIGNMENT,
            event.getDriverId());
}
    // ==============================
    // Private Helper
    // ==============================

    private void createKafkaNotification(
            String title,
            String message,
            NotificationType type,
            UUID recipientId) {

        Notification notification = Notification.builder()
                .title(title)
                .message(message)
                .type(type)
                .status(NotificationStatus.UNREAD)
                .recipientId(recipientId)
                .createdAt(LocalDateTime.now())
                .build();

        repository.save(notification);

        log.info("Kafka notification saved successfully.");
    }
}