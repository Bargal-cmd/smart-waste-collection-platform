package com.smartwaste.tracking.kafka.producer;

import java.nio.charset.StandardCharsets;

import org.apache.kafka.clients.producer.ProducerRecord;
import org.slf4j.MDC;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import com.smartwaste.common.kafka.constants.KafkaTopics;
import com.smartwaste.common.kafka.event.VehicleLocationEvent;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@RequiredArgsConstructor
public class VehicleLocationEventProducer {

    private static final String REQUEST_ID_HEADER = "X-Request-ID";
    private final RouteDeviationEventProducer routeDeviationEventProducer;

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void publishLocationEvent(VehicleLocationEvent event) {

        String requestId = MDC.get("requestId");

        ProducerRecord<String, Object> record =
                new ProducerRecord<>(
                        KafkaTopics.VEHICLE_LOCATION,
                        event.getVehicleId().toString(),
                        event
                );

        if (requestId != null && !requestId.isBlank()) {
            record.headers().add(
                    REQUEST_ID_HEADER,
                    requestId.getBytes(StandardCharsets.UTF_8)
            );
        }

        kafkaTemplate.send(record);

        log.info(
                "Published VehicleLocationEvent: vehicleId={}, requestId={}",
                event.getVehicleId(),
                requestId
        );
    }
}