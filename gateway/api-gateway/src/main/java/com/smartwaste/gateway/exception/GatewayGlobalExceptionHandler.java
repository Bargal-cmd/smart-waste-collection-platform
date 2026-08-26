package com.smartwaste.gateway.exception;

import java.time.LocalDateTime;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.retry.RetryException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GatewayGlobalExceptionHandler {

    private static final String REQUEST_ID_ATTRIBUTE = "requestId";

    private static final Logger log =
            LoggerFactory.getLogger(GatewayGlobalExceptionHandler.class);

    // ==========================
    // 503 - Downstream Unavailable
    // ==========================

    @ExceptionHandler(RetryException.class)
    public ResponseEntity<ErrorResponse> handleRetryException(
            RetryException ex,
            HttpServletRequest request) {

        String requestId = getRequestId(request);

        log.error(
                "Downstream service unavailable: requestId={}, method={}, path={}",
                requestId,
                request.getMethod(),
                request.getRequestURI(),
                ex
        );

        ErrorResponse response = new ErrorResponse(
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

    // ==========================
    // 500 - Unexpected Gateway Error
    // ==========================

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(
            Exception ex,
            HttpServletRequest request) {

        String requestId = getRequestId(request);

        log.error(
                "Unhandled gateway exception: requestId={}, method={}, path={}",
                requestId,
                request.getMethod(),
                request.getRequestURI(),
                ex
        );

        ErrorResponse response = new ErrorResponse(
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

    // ==========================
    // Request ID
    // ==========================

    private String getRequestId(HttpServletRequest request) {

        return (String) request.getAttribute(
                REQUEST_ID_ATTRIBUTE
        );
    }
}