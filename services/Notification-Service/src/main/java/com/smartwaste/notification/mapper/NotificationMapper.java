package com.smartwaste.notification.mapper;

import java.time.LocalDateTime;

import org.springframework.stereotype.Component;

import com.smartwaste.notification.dto.request.NotificationRequest;
import com.smartwaste.notification.dto.responce.NotificationResponse;
import com.smartwaste.notification.entity.Notification;
import com.smartwaste.notification.enums.NotificationStatus;

@Component
public class NotificationMapper {

    /**
     * Convert Request DTO -> Entity
     */
    public Notification toEntity(NotificationRequest request) {

        return Notification.builder()
                .title(request.getTitle())
                .message(request.getMessage())
                .type(request.getType())
                .recipientId(request.getRecipientId())
                .status(NotificationStatus.UNREAD)
                .createdAt(LocalDateTime.now())
                .build();
    }

    /**
     * Convert Entity -> Response DTO
     */
    public NotificationResponse toResponse(Notification notification) {

        return NotificationResponse.builder()
                .id(notification.getId())
                .title(notification.getTitle())
                .message(notification.getMessage())
                .type(notification.getType())
                .status(notification.getStatus())
                .recipientId(notification.getRecipientId())
                .createdAt(notification.getCreatedAt())
                .readAt(notification.getReadAt())
                .build();
    }
}