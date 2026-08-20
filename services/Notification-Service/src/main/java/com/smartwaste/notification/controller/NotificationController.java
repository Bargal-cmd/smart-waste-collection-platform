package com.smartwaste.notification.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.smartwaste.notification.dto.NotificationRequest;
import com.smartwaste.notification.dto.NotificationResponse;
import com.smartwaste.notification.service.NotificationService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@SecurityRequirement(name = "Bearer Authentication")
@RequestMapping("/api/v1/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    // Create Notification
    @PostMapping
    public ResponseEntity<NotificationResponse> createNotification(
            @Valid @RequestBody NotificationRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(notificationService.createNotification(request));
    }

    // Get All Notifications
    @GetMapping
    public ResponseEntity<List<NotificationResponse>> getAllNotifications() {

        return ResponseEntity.ok(notificationService.getAllNotifications());
    }

    // Get Notification By Id
    @GetMapping("/{id}")
    public ResponseEntity<NotificationResponse> getNotificationById(
            @PathVariable UUID id) {

        return ResponseEntity.ok(notificationService.getNotificationById(id));
    }

    // Get Notifications By Recipient
    @GetMapping("/recipient/{recipientId}")
    public ResponseEntity<List<NotificationResponse>>
            getNotificationsByRecipient(@PathVariable UUID recipientId) {

        return ResponseEntity.ok(
                notificationService.getNotificationsByRecipient(recipientId));
    }

    // Get Unread Notifications
    @GetMapping("/unread")
    public ResponseEntity<List<NotificationResponse>>
            getUnreadNotifications() {

        return ResponseEntity.ok(
                notificationService.getUnreadNotifications());
    }

    // Mark Notification As Read
    @PutMapping("/{id}/read")
    public ResponseEntity<NotificationResponse> markAsRead(
            @PathVariable UUID id) {

        return ResponseEntity.ok(
                notificationService.markAsRead(id));
    }

    // Delete Notification
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteNotification(
            @PathVariable UUID id) {

        notificationService.deleteNotification(id);

        return ResponseEntity.noContent().build();
    }
}