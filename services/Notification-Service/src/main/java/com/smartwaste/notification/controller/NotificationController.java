package com.smartwaste.notification.controller;


import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.smartwaste.notification.dto.request.NotificationRequest;
import com.smartwaste.notification.dto.responce.NotificationResponse;
import com.smartwaste.notification.dto.responce.PageResponse;
import com.smartwaste.notification.service.NotificationService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;

@RestController
@SecurityRequirement(name = "Bearer Authentication")
@RequestMapping("/api/v1/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    // ==========================
    // Create Notification
    // ==========================

    @PostMapping
    public ResponseEntity<NotificationResponse> createNotification(
            @Valid @RequestBody NotificationRequest request) {

        NotificationResponse response =
                notificationService.createNotification(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // ==========================
    // Get All Notifications
    // ==========================
    @GetMapping
    public ResponseEntity<PageResponse<NotificationResponse>> getAllNotifications(
            @RequestParam(defaultValue = "0")
            @Min(
                    value = 0,
                    message = "Page must be greater than or equal to 0"
            )
            int page,

            @RequestParam(defaultValue = "20")
            @Min(
                    value = 1,
                    message = "Size must be at least 1"
            )
            @Max(
                    value = 100,
                    message = "Size must not exceed 100"
            )
            int size,

            @RequestParam(defaultValue = "createdAt,desc")
            String sort) {

        PageResponse<NotificationResponse> response =
                notificationService.getAllNotifications(
                        page,
                        size,
                        sort
                );

        return ResponseEntity.ok(response);
    }
    // ==========================
    // Get Notification By ID
    // ==========================

    @GetMapping("/{id}")
    public ResponseEntity<NotificationResponse> getNotificationById(
            @PathVariable UUID id) {

        NotificationResponse response =
                notificationService.getNotificationById(id);

        return ResponseEntity.ok(response);
    }

    // ==========================
    // Get By Recipient
    // ==========================

    @GetMapping("/recipient/{recipientId}")
    public ResponseEntity<PageResponse<NotificationResponse>>
            getNotificationsByRecipient(
                    @PathVariable UUID recipientId,

                    @RequestParam(defaultValue = "0")
                    @Min(
                            value = 0,
                            message = "Page must be greater than or equal to 0"
                    )
                    int page,

                    @RequestParam(defaultValue = "20")
                    @Min(
                            value = 1,
                            message = "Size must be at least 1"
                    )
                    @Max(
                            value = 100,
                            message = "Size must not exceed 100"
                    )
                    int size) {

        PageResponse<NotificationResponse> response =
                notificationService.getNotificationsByRecipient(
                        recipientId,
                        page,
                        size
                );

        return ResponseEntity.ok(response);
    }

    // ==========================
    // Get Unread Notifications
    // ==========================

    @GetMapping("/unread")
    public ResponseEntity<PageResponse<NotificationResponse>>
            getUnreadNotifications(

                    @RequestParam(defaultValue = "0")
                    @Min(
                            value = 0,
                            message = "Page must be greater than or equal to 0"
                    )
                    int page,

                    @RequestParam(defaultValue = "20")
                    @Min(
                            value = 1,
                            message = "Size must be at least 1"
                    )
                    @Max(
                            value = 100,
                            message = "Size must not exceed 100"
                    )
                    int size) {

        PageResponse<NotificationResponse> response =
                notificationService.getUnreadNotifications(
                        page,
                        size
                );

        return ResponseEntity.ok(response);
    }
    // ==========================
    // Mark As Read
    // ==========================

    @PutMapping("/{id}/read")
    public ResponseEntity<NotificationResponse> markAsRead(
            @PathVariable UUID id) {

        NotificationResponse response =
                notificationService.markAsRead(id);

        return ResponseEntity.ok(response);
    }

    // ==========================
    // Delete Notification
    // ==========================

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteNotification(
            @PathVariable UUID id) {

        notificationService.deleteNotification(id);

        return ResponseEntity.noContent().build();
    }
}