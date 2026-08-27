package com.smartwaste.notification.dto.response;

import java.time.LocalDateTime;
import java.util.UUID;

import com.smartwaste.notification.enums.NotificationStatus;
import com.smartwaste.notification.enums.NotificationType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NotificationResponse {

    private UUID id;

    private String title;

    private String message;

    private NotificationType type;

    private NotificationStatus status;

    private UUID recipientId;

    private LocalDateTime createdAt;

    private LocalDateTime readAt;
}