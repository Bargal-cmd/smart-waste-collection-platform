package com.smartwaste.tracking.kafka.consumer;

import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.UUID;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.common.header.Header;
import org.slf4j.MDC;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.smartwaste.common.kafka.enums.EventType;
import com.smartwaste.common.kafka.event.RouteDeviationEvent;
import com.smartwaste.common.kafka.event.VehicleLocationEvent;
import com.smartwaste.tracking.geofence.GeofenceDetector;
import com.smartwaste.tracking.kafka.producer.RouteDeviationEventProducer;
import com.smartwaste.tracking.route.RouteCache;
import com.smartwaste.tracking.route.detector.RouteDeviationDetector;
import com.smartwaste.tracking.route.entity.VehicleRouteHistory;
import com.smartwaste.tracking.route.model.RouteData;
import com.smartwaste.tracking.route.repository.VehicleRouteHistoryRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class VehicleLocationEventConsumer {

    private final GeofenceDetector geofenceDetector;

    private final RouteCache routeCache;

    private final VehicleRouteHistoryRepository historyRepository;
    private final RouteDeviationEventProducer routeDeviationEventProducer;

    private final RouteDeviationDetector routeDeviationDetector;

    @KafkaListener(
            topics = "vehicle-location",
            groupId = "tracking-location",
            containerFactory = "vehicleLocationKafkaListenerContainerFactory"
    )
    public void consume(
            ConsumerRecord<String, VehicleLocationEvent> record) {

        String correlationId = null;

        Header header =
                record.headers().lastHeader("correlationId");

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

            VehicleLocationEvent event = record.value();

            log.info(
                    "Received Vehicle Location Event: vehicleId={}, eventId={}, correlationId={}",
                    event.getVehicleId(),
                    event.getEventId(),
                    correlationId
            );

            /*
             * Resolve assigned route
             */
       
            /*
             * Save vehicle route history
             * + Route deviation detection
             */
            RouteData route =
                    routeCache.getByVehicleId(event.getVehicleId());

            if (route != null) {

                VehicleRouteHistory history =
                        VehicleRouteHistory.builder()
                                .vehicleId(event.getVehicleId())
                                .routeId(route.getRouteId())
                                .latitude(event.getLatitude())
                                .longitude(event.getLongitude())
                                .speed(event.getSpeed())
                                .heading(event.getHeading())
                                .recordedAt(event.getEventTime())
                                .build();

                historyRepository.save(history);

                log.info(
                        "Vehicle route history saved: vehicleId={}, routeId={}, latitude={}, longitude={}",
                        event.getVehicleId(),
                        route.getRouteId(),
                        event.getLatitude(),
                        event.getLongitude()
                );

                double distanceFromRoute =
                        routeDeviationDetector.calculateMinimumDistance(
                                route.getRouteId(),
                                event.getLatitude(),
                                event.getLongitude()
                        );

                double deviationThreshold =
                        routeDeviationDetector.getDeviationThresholdMeters();

                if (distanceFromRoute != Double.MAX_VALUE) {

                    boolean deviationStarted =
                            routeDeviationDetector.hasDeviationStarted(
                                    event.getVehicleId(),
                                    route.getRouteId(),
                                    distanceFromRoute
                            );

                    if (deviationStarted) {

                        log.warn(
                                "ROUTE DEVIATION DETECTED: vehicleId={}, routeId={}, " +
                                "latitude={}, longitude={}, distanceFromRoute={}m, threshold={}m",
                                event.getVehicleId(),
                                route.getRouteId(),
                                event.getLatitude(),
                                event.getLongitude(),
                                distanceFromRoute,
                                deviationThreshold
                        );

                        RouteDeviationEvent deviationEvent =
                                RouteDeviationEvent.builder()
                                        .eventId(UUID.randomUUID())
                                        .vehicleId(event.getVehicleId())
                                        .routeId(route.getRouteId())
                                        .latitude(event.getLatitude())
                                        .longitude(event.getLongitude())
                                        .distanceFromRoute(distanceFromRoute)
                                        .deviationThreshold(deviationThreshold)
                                        .eventType(
                                                EventType.ROUTE_DEVIATION_DETECTED
                                        )
                                        .eventTime(
                                                event.getEventTime() != null
                                                        ? event.getEventTime()
                                                        : LocalDateTime.now()
                                        )
                                        .build();

                        routeDeviationEventProducer.publish(
                                deviationEvent
                        );

                        log.info(
                                "Route deviation event published: vehicleId={}, routeId={}, distanceFromRoute={}m",
                                event.getVehicleId(),
                                route.getRouteId(),
                                distanceFromRoute
                        );
                    }

                } else {

                    log.warn(
                            "Skipping route deviation detection: " +
                            "route points unavailable: routeId={}",
                            route.getRouteId()
                    );
                }

            } else {

                log.warn(
                        "Cannot process route tracking: " +
                        "no route assigned to vehicle: vehicleId={}",
                        event.getVehicleId()
                );
            }

            geofenceDetector.detect(
                    event.getVehicleId(),
                    event.getLatitude(),
                    event.getLongitude()
            );

        } finally {

            MDC.remove("requestId");
        }
    }
}