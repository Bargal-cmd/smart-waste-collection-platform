package com.smartwaste.route.kafka.producer;

import org.slf4j.MDC;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Component;

import com.smartwaste.common.kafka.constants.KafkaTopics;
import com.smartwaste.common.kafka.event.RouteEvent;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@RequiredArgsConstructor
public class RouteEventProducer {

    private static final String REQUEST_ID_HEADER = "X-Request-ID";

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void publishRouteEvent(RouteEvent event) {

        String requestId = MDC.get("requestId");

        Message<RouteEvent> message = MessageBuilder
                .withPayload(event)
                .setHeader(
                        KafkaHeaders.TOPIC,
                        KafkaTopics.ROUTE_EVENTS
                )
                .setHeader(
                        REQUEST_ID_HEADER,
                        requestId
                )
                .build();

        kafkaTemplate.send(message);

        log.info(
                "Published Route Event [{}] for Route ID: {}, requestId={}",
                event.getEventType(),
                event.getRouteId(),
                requestId
        );
    }
}