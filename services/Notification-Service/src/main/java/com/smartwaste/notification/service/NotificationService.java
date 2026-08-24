package com.smartwaste.notification.service;

import java.util.List;
import java.util.UUID;

import com.smartwaste.notification.dto.NotificationRequest;
import com.smartwaste.notification.dto.NotificationResponse;

public interface NotificationService {

    NotificationResponse createNotification(
            NotificationRequest request);

    List<NotificationResponse> getAllNotifications();

    NotificationResponse getNotificationById(UUID id);

    List<NotificationResponse> getNotificationsByRecipient(
            UUID recipientId);

    List<NotificationResponse> getUnreadNotifications();

    NotificationResponse markAsRead(UUID id);

    void deleteNotification(UUID id);
}