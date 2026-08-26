package com.smartwaste.notification.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.smartwaste.notification.entity.Notification;
import com.smartwaste.notification.enums.NotificationStatus;
import com.smartwaste.notification.enums.NotificationType;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, UUID> {

    // Get all notifications of a recipient
    List<Notification> findByRecipientId(UUID recipientId);

    // Get notifications by status
    List<Notification> findByStatus(NotificationStatus status);

    // Get notifications by type
    List<Notification> findByType(NotificationType type);

    // Get notifications of a recipient with status
    List<Notification> findByRecipientIdAndStatus(
            UUID recipientId,
            NotificationStatus status);

    // Count unread notifications
    long countByRecipientIdAndStatus(
            UUID recipientId,
            NotificationStatus status);
    Page<Notification> findByRecipientIdOrderByCreatedAtDesc(
            UUID recipientId,
            Pageable pageable);

    Page<Notification> findByStatusOrderByCreatedAtDesc(
            NotificationStatus status,
            Pageable pageable);
}