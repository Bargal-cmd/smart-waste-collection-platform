package com.smartwaste.notification.kafka.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.smartwaste.common.kafka.constants.KafkaTopics;
import com.smartwaste.common.kafka.event.RouteEvent;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class RouteEventConsumer {

    @KafkaListener(
            topics = KafkaTopics.ROUTE_EVENTS,
            groupId = "notification-group")
    public void consumeRouteEvent(RouteEvent event) {

        log.info("Received Route Event: {}", event);

        // TODO:
        // Convert RouteEvent -> Notification entity
        // Save notification
        // Send WebSocket/Push notification (future)
    }
}