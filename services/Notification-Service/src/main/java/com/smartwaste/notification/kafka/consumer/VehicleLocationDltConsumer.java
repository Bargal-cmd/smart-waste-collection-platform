package com.smartwaste.notification.kafka.consumer;

import java.nio.charset.StandardCharsets;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.slf4j.MDC;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.smartwaste.common.kafka.constants.KafkaConsumerGroups;
import com.smartwaste.common.kafka.constants.KafkaTopics;
import com.smartwaste.common.kafka.event.VehicleLocationEvent;
import com.smartwaste.notification.service.NotificationEventService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@RequiredArgsConstructor
public class VehicleLocationDltConsumer {

    private static final String REQUEST_ID_HEADER = "X-Request-ID";

    private final NotificationEventService notificationEventService;

    @KafkaListener(
            topics = KafkaTopics.VEHICLE_LOCATION_DLT,
            groupId = KafkaConsumerGroups.NOTIFICATION_DLT,
            containerFactory = "kafkaDltListenerContainerFactory"
    )
    public void consume(
            ConsumerRecord<String, VehicleLocationEvent> record) {

        VehicleLocationEvent event = record.value();

        String requestId = null;

        var header = record.headers()
                .lastHeader(REQUEST_ID_HEADER);

        if (header != null) {
            requestId = new String(
                    header.value(),
                    StandardCharsets.UTF_8
            );
        }

        try {

            if (requestId != null && !requestId.isBlank()) {
                MDC.put("requestId", requestId);
            }

            log.warn(
                    "Received Vehicle Location DLT event: " +
                    "eventId={}, vehicleId={}, partition={}, offset={}, requestId={}",
                    event.getEventId(),
                    event.getVehicleId(),
                    record.partition(),
                    record.offset(),
                    requestId
            );

            // Invalid event
            if (event.getEventId() == null) {

                log.error(
                        "Invalid DLT event ignored: eventId=null, " +
                        "vehicleId={}, partition={}, offset={}",
                        event.getVehicleId(),
                        record.partition(),
                        record.offset()
                );

                return;
            }

            notificationEventService.processVehicleLocationEvent(event);

            log.info(
                    "Vehicle Location DLT event reprocessed successfully: " +
                    "eventId={}, vehicleId={}",
                    event.getEventId(),
                    event.getVehicleId()
            );

        } finally {
            MDC.remove("requestId");
        }
    }
}