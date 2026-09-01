package com.smartwaste.tracking.websocket;

import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

import com.smartwaste.tracking.dto.response.LocationResponse;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class LocationWebSocketPublisher {

    private final SimpMessagingTemplate messagingTemplate;

    public void publishLocation(LocationResponse location) {

        messagingTemplate.convertAndSend(
                "/topic/vehicles/"
                        + location.getVehicleId()
                        + "/location",
                location
        );
    }
}