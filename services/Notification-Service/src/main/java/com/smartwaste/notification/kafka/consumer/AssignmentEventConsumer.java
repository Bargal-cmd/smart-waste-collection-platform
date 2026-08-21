package com.smartwaste.notification.kafka.consumer;

import java.nio.charset.StandardCharsets;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.slf4j.MDC;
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

    private static final String CORRELATION_ID = "correlationId";

    private final NotificationService notificationService;

    @KafkaListener(
        topics = KafkaTopics.ASSIGNMENT_EVENTS,
        groupId = "notification-group")
    public void consume(
            ConsumerRecord<String, AssignmentEvent> record) {

        AssignmentEvent event = record.value();

        String correlationId = null;

        var header = record.headers()
                .lastHeader(CORRELATION_ID);

        if (header != null) {
            correlationId = new String(
                    header.value(),
                    StandardCharsets.UTF_8
            );
        }

        try {

            if (correlationId != null && !correlationId.isBlank()) {
                MDC.put("requestId", correlationId);
            }

            log.info(
                    "Received Assignment Event: event={} correlationId={}",
                    event,
                    correlationId
            );

            notificationService.handleAssignmentEvent(event);

        } finally {
            MDC.remove("requestId");
        }
    }
}