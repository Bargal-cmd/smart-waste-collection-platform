package com.smartwaste.notification.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smartwaste.notification.entity.ProcessedKafkaEvent;

public interface ProcessedKafkaEventRepository
        extends JpaRepository<ProcessedKafkaEvent, UUID> {

    boolean existsByEventId(UUID eventId);
}