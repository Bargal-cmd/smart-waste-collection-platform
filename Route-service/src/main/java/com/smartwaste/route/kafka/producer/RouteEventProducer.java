package com.smartwaste.route.kafka.producer;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import com.smartwaste.common.kafka.constants.KafkaTopics;
import com.smartwaste.common.kafka.event.RouteEvent;
import com.smartwaste.route.kafka.mapper.RouteEventMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@RequiredArgsConstructor
public class RouteEventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final RouteEventMapper routeEventMapper;

    public void publishRouteEvent(RouteEvent event) {

        kafkaTemplate.send(
                KafkaTopics.ROUTE_EVENTS,
                event.getRouteId().toString(),
                event);

        log.info(
                "Published Route Event [{}] for Route ID: {}",
                event.getEventType(),
                event.getRouteId());
    }
}