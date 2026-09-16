package com.smartwaste.tracking.route.kafka;

import java.nio.charset.StandardCharsets;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.common.header.Header;
import org.slf4j.MDC;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.smartwaste.common.kafka.constants.KafkaConsumerGroups;
import com.smartwaste.common.kafka.constants.KafkaTopics;
import com.smartwaste.common.kafka.enums.EventType;
import com.smartwaste.common.kafka.event.RoutePointEvent;
import com.smartwaste.tracking.route.RoutePointCache;
import com.smartwaste.tracking.route.model.RoutePointData;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class RoutePointEventConsumer {

    private static final String CORRELATION_ID_HEADER = "correlationId";

    private final RoutePointCache routePointCache;

    @KafkaListener(
            topics = KafkaTopics.ROUTE_POINT_EVENTS,
            groupId = KafkaConsumerGroups.TRACKING_ROUTE_POINT,
            containerFactory = "routePointEventKafkaListenerContainerFactory"
    )
    public void consume(
            ConsumerRecord<String, RoutePointEvent> record) {

        RoutePointEvent event = record.value();

        String correlationId = null;

        Header header =
                record.headers().lastHeader(
                        CORRELATION_ID_HEADER
                );

        if (header != null) {
            correlationId = new String(
                    header.value(),
                    StandardCharsets.UTF_8
            );
        }

        try {

            if (correlationId != null
                    && !correlationId.isBlank()) {

                MDC.put("requestId", correlationId);
            }

            log.info(
                    "Received Route Point Event: pointId={}, routeId={}, sequence={}, eventType={}, correlationId={}",
                    event.getPointId(),
                    event.getRouteId(),
                    event.getSequence(),
                    event.getEventType(),
                    correlationId
            );

            processEvent(event);

        } catch (Exception ex) {

            log.error(
                    "Failed to process Route Point Event: pointId={}, routeId={}, eventType={}, correlationId={}",
                    event.getPointId(),
                    event.getRouteId(),
                    event.getEventType(),
                    correlationId,
                    ex
            );

            throw ex;

        } finally {

            MDC.remove("requestId");
        }
    }

    private void processEvent(RoutePointEvent event) {

        if (event.getEventType() == EventType.ROUTE_POINT_CREATED) {

            RoutePointData point =
                    RoutePointData.builder()
                            .pointId(event.getPointId())
                            .routeId(event.getRouteId())
                            .sequence(event.getSequence())
                            .latitude(event.getLatitude())
                            .longitude(event.getLongitude())
                            .build();

            routePointCache.put(point);

            log.info(
                    "Route point added to cache: routeId={}, pointId={}, sequence={}",
                    event.getRouteId(),
                    event.getPointId(),
                    event.getSequence()
            );

        } else if (
                event.getEventType()
                        == EventType.ROUTE_POINT_DELETED) {

            routePointCache.remove(
                    event.getRouteId(),
                    event.getPointId()
            );

            log.info(
                    "Route point removed from cache: routeId={}, pointId={}",
                    event.getRouteId(),
                    event.getPointId()
            );
        }
    }
}