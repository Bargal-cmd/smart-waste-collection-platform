package com.smartwaste.notification.kafka.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.smartwaste.common.kafka.event.DriverEvent;
import com.smartwaste.notification.service.NotificationService;
import com.smartwaste.common.kafka.constants.KafkaTopics;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class DriverEventConsumer {

    private final NotificationService notificationService;

    @KafkaListener(
            topics = KafkaTopics.DRIVER_EVENTS,
            groupId = "notification-group")
    public void consume(DriverEvent event) {

        log.info("Received Driver Event: {}", event);

        notificationService.handleDriverEvent(event);
    }
}