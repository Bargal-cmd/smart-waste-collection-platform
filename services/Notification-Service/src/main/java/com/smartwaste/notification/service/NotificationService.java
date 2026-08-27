package com.smartwaste.notification.service;

import java.util.List;
import java.util.UUID;

import com.smartwaste.notification.dto.request.NotificationRequest;
import com.smartwaste.notification.dto.response.NotificationResponse;
import com.smartwaste.notification.dto.response.PageResponse;

public interface NotificationService {

    NotificationResponse createNotification(
            NotificationRequest request);

    PageResponse<NotificationResponse> getAllNotifications(
            int page,
            int size,
            String sort);

    NotificationResponse getNotificationById(
            UUID id);

    PageResponse<NotificationResponse> getNotificationsByRecipient(
            UUID recipientId,
            int page,
            int size);

    PageResponse<NotificationResponse> getUnreadNotifications(
            int page,
            int size);

    NotificationResponse markAsRead(
            UUID id);

    void deleteNotification(
            UUID id);
}