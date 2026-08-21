package com.smartwaste.gateway.exception;

import java.time.LocalDateTime;

public record GatewayErrorResponse(
        int status,
        String error,
        String message,
        String path,
        String requestId,
        LocalDateTime timestamp
) {
}