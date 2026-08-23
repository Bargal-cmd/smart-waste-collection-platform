package com.smartwaste.gateway.exception;

import java.time.LocalDateTime;

import org.springframework.core.retry.RetryException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GatewayGlobalExceptionHandler {

    private static final String REQUEST_ID_ATTRIBUTE = "requestId";

    @ExceptionHandler(RetryException.class)
    public ResponseEntity<GatewayErrorResponse> handleRetryException(
            RetryException ex,
            HttpServletRequest request) {

        String requestId =
                (String) request.getAttribute(REQUEST_ID_ATTRIBUTE);

        GatewayErrorResponse response = new GatewayErrorResponse(
                HttpStatus.SERVICE_UNAVAILABLE.value(),
                "SERVICE_UNAVAILABLE",
                "Downstream service is currently unavailable",
                request.getRequestURI(),
                requestId,
                LocalDateTime.now()
        );

        return ResponseEntity
                .status(HttpStatus.SERVICE_UNAVAILABLE)
                .body(response);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<GatewayErrorResponse> handleGenericException(
            Exception ex,
            HttpServletRequest request) {

        String requestId =
                (String) request.getAttribute(REQUEST_ID_ATTRIBUTE);

        GatewayErrorResponse response = new GatewayErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "INTERNAL_SERVER_ERROR",
                "An unexpected error occurred",
                request.getRequestURI(),
                requestId,
                LocalDateTime.now()
        );

        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(response);
    }
}