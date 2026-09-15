package com.smartwaste.tracking.route.kafka;

import java.nio.charset.StandardCharsets;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.slf4j.MDC;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.smartwaste.common.kafka.constants.KafkaConsumerGroups;
import com.smartwaste.common.kafka.constants.KafkaTopics;
import com.smartwaste.common.kafka.enums.EventType;
import com.smartwaste.common.kafka.event.RouteEvent;
import com.smartwaste.tracking.route.RouteCache;
import com.smartwaste.tracking.route.model.RouteData;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class RouteEventConsumer {

    private static final String CORRELATION_ID_HEADER = "correlationId";

    private final RouteCache routeCache;

    @KafkaListener(
            topics = KafkaTopics.ROUTE_EVENTS,
            groupId = KafkaConsumerGroups.TRACKING_ROUTE,
            containerFactory = "routeEventKafkaListenerContainerFactory"
    )
    public void consume(
            ConsumerRecord<String, RouteEvent> record) {

        RouteEvent event = record.value();

        String correlationId = null;

        var header =
                record.headers().lastHeader(CORRELATION_ID_HEADER);

        if (header != null) {
            correlationId =
                    new String(
                            header.value(),
                            StandardCharsets.UTF_8);
        }

        try {

            if (correlationId != null
                    && !correlationId.isBlank()) {

                MDC.put("requestId", correlationId);
            }

            log.info(
                    "Received Route Event: routeId={}, areaId={}, vehicleId={}, eventType={}, correlationId={}",
                    event.getRouteId(),
                    event.getAreaId(),
                    event.getAssignedVehicleId(),
                    event.getEventType(),
                    correlationId
            );

            processEvent(event);

        } finally {
            MDC.remove("requestId");
        }
    }

    private void processEvent(RouteEvent event) {

        if (event.getEventType() == null) {

            log.warn(
                    "Received Route event without eventType: routeId={}",
                    event.getRouteId()
            );

            return;
        }

        switch (event.getEventType()) {

            case ROUTE_CREATED, ROUTE_UPDATED -> {

                RouteData route = RouteData.builder()
                        .routeId(event.getRouteId())
                        .routeCode(event.getRouteCode())
                        .routeName(event.getRouteName())
                        .areaId(event.getAreaId())
                        .assignedVehicleId(
                                event.getAssignedVehicleId())
                        .status(event.getStatus())
                        .build();

                routeCache.put(route);

                log.info(
                        "Route cache updated: routeId={}, areaId={}, vehicleId={}, eventType={}",
                        event.getRouteId(),
                        event.getAreaId(),
                        event.getAssignedVehicleId(),
                        event.getEventType()
                );
            }

            case ROUTE_DELETED -> {

                routeCache.remove(event.getRouteId());

                log.info(
                        "Route removed from cache: routeId={}",
                        event.getRouteId()
                );
            }

            default -> log.debug(
                    "Ignoring unsupported Route event: eventType={}",
                    event.getEventType()
            );
        }
    }
}