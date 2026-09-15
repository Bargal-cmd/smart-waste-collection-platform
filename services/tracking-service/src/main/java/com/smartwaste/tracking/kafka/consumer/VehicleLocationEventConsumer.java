package com.smartwaste.tracking.kafka.consumer;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import com.smartwaste.common.kafka.event.VehicleLocationEvent;
import com.smartwaste.tracking.geofence.GeofenceDetector;
import org.apache.kafka.common.header.Header;
import org.slf4j.MDC;

import java.nio.charset.StandardCharsets;

@Component
@RequiredArgsConstructor
@Slf4j
public class VehicleLocationEventConsumer {

    private final GeofenceDetector geofenceDetector;

    @KafkaListener(
    	    topics = "vehicle-location",
    	    groupId = "tracking-location",
    	    containerFactory = "vehicleLocationKafkaListenerContainerFactory"
    	)
    	public void consume(ConsumerRecord<String, VehicleLocationEvent> record) {

    	    String correlationId = null;

    	    Header header = record.headers().lastHeader("correlationId");

    	    if (header != null) {
    	        correlationId = new String(
    	                header.value(),
    	                StandardCharsets.UTF_8
    	        );
    	    }

    	    try {
    	        if (correlationId != null) {
    	            MDC.put("requestId", correlationId);
    	        }

    	        VehicleLocationEvent event = record.value();

    	        log.info(
    	            "Received Vehicle Location Event: vehicleId={}, eventId={}, correlationId={}",
    	            event.getVehicleId(),
    	            event.getEventId(),
    	            correlationId
    	        );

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