package com.smartwaste.notification.kafka.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.smartwaste.common.kafka.constants.KafkaTopics;
import com.smartwaste.common.kafka.event.AssignmentEvent;
import com.smartwaste.notification.service.NotificationService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
@RequiredArgsConstructor
public class AssignmentEventConsumer {

    private final NotificationService notificationService;

    @KafkaListener(
        topics = KafkaTopics.ASSIGNMENT_EVENTS,
        groupId = "notification-group")
    public void consume(AssignmentEvent event) {

        log.info("Received Assignment Event: {}", event);

        notificationService.handleAssignmentEvent(event);
    }
}