package com.smartwaste.tracking.websocket;

import org.springframework.messaging.Message;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.simp.stomp.StompCommand;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.messaging.support.ChannelInterceptor;
import org.springframework.messaging.support.MessageHeaderAccessor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class WebSocketAuthorizationInterceptor
        implements ChannelInterceptor {

    @Override
    public Message<?> preSend(
            Message<?> message,
            MessageChannel channel) {

        StompHeaderAccessor accessor =
                MessageHeaderAccessor.getAccessor(
                        message,
                        StompHeaderAccessor.class);

        if (accessor == null) {
            return message;
        }

        if (StompCommand.SUBSCRIBE.equals(accessor.getCommand())) {

            Authentication authentication =
                    (Authentication) accessor.getUser();

            if (authentication == null
                    || !authentication.isAuthenticated()) {

                throw new IllegalArgumentException(
                        "WebSocket authentication required");
            }

            boolean hasTrackingRead =
                    authentication.getAuthorities()
                            .stream()
                            .anyMatch(authority ->
                                    authority.getAuthority()
                                            .equals(
                                                    "SCOPE_tracking.read"
                                            ));

            if (!hasTrackingRead) {
                throw new IllegalArgumentException(
                        "Insufficient permission for vehicle tracking");
            }
        }

        return message;
    }
}