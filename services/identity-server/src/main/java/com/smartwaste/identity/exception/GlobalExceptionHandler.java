package com.smartwaste.identity.exception;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final String REQUEST_ID = "X-Request-ID";

    private static final Logger log =
            LoggerFactory.getLogger(GlobalExceptionHandler.class);

    // ==========================
    // 400 - Validation Error
    // ==========================

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidation(
            MethodArgumentNotValidException ex,
            HttpServletRequest request) {

        String message = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error ->
                        error.getField()
                                + ": "
                                + error.getDefaultMessage())
                .collect(Collectors.joining(", "));

        String requestId = request.getHeader(REQUEST_ID);

        log.warn(
                "Validation failed: requestId={}, path={}, message={}",
                requestId,
                request.getRequestURI(),
                message
        );

        return build(
                HttpStatus.BAD_REQUEST,
                "VALIDATION_ERROR",
                message,
                request
        );
    }

    // ==========================
    // 404/4xx - WSO2 Client Error
    // ==========================

    @ExceptionHandler(HttpClientErrorException.class)
    public ResponseEntity<ErrorResponse> handleHttpClientError(
            HttpClientErrorException ex,
            HttpServletRequest request) {

        String requestId = request.getHeader(REQUEST_ID);

        log.warn(
                "WSO2/client error: requestId={}, status={}, path={}, message={}",
                requestId,
                ex.getStatusCode().value(),
                request.getRequestURI(),
                ex.getMessage()
        );

        return build(
                HttpStatus.valueOf(ex.getStatusCode().value()),
                "EXTERNAL_SERVICE_ERROR",
                "External service request failed",
                request
        );
    }

    // ==========================
    // 503 - WSO2 Unavailable
    // ==========================

    @ExceptionHandler(Wso2UnavailableException.class)
    public ResponseEntity<ErrorResponse> handleWso2Unavailable(
            Wso2UnavailableException ex,
            HttpServletRequest request) {

        String requestId = request.getHeader(REQUEST_ID);

        log.error(
                "WSO2 service unavailable: requestId={}, path={}",
                requestId,
                request.getRequestURI(),
                ex
        );

        return build(
                HttpStatus.SERVICE_UNAVAILABLE,
                "WSO2_UNAVAILABLE",
                "Identity provider is currently unavailable",
                request
        );
    }

    // ==========================
    // 5xx - External Server Error
    // ==========================

    @ExceptionHandler(HttpServerErrorException.class)
    public ResponseEntity<ErrorResponse> handleServerError(
            HttpServerErrorException ex,
            HttpServletRequest request) {

        String requestId = request.getHeader(REQUEST_ID);

        log.error(
                "External service error: requestId={}, status={}, path={}",
                requestId,
                ex.getStatusCode().value(),
                request.getRequestURI(),
                ex
        );

        return build(
                HttpStatus.valueOf(ex.getStatusCode().value()),
                "EXTERNAL_SERVICE_ERROR",
                "External service request failed",
                request
        );
    }

    // ==========================
    // 400 - Illegal Argument
    // ==========================

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> handleIllegalArgument(
            IllegalArgumentException ex,
            HttpServletRequest request) {

        String requestId = request.getHeader(REQUEST_ID);

        log.warn(
                "Invalid argument: requestId={}, path={}, message={}",
                requestId,
                request.getRequestURI(),
                ex.getMessage()
        );

        return build(
                HttpStatus.BAD_REQUEST,
                "INVALID_ARGUMENT",
                ex.getMessage(),
                request
        );
    }

    // ==========================
    // 409 - Database Constraint
    // ==========================

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErrorResponse> handleDataIntegrityViolation(
            DataIntegrityViolationException ex,
            HttpServletRequest request) {

        String requestId = request.getHeader(REQUEST_ID);

        log.error(
                "Database constraint violation: requestId={}, method={}, path={}",
                requestId,
                request.getMethod(),
                request.getRequestURI(),
                ex
        );

        return build(
                HttpStatus.CONFLICT,
                "DATA_INTEGRITY_VIOLATION",
                "The requested operation violates a database constraint",
                request
        );
    }

    // ==========================
    // 500 - Unexpected Error
    // ==========================

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleException(
            Exception ex,
            HttpServletRequest request) {

        String requestId = request.getHeader(REQUEST_ID);

        /*
         * Log the complete exception and stack trace.
         * Do not expose internal exception details to the client.
         */
        log.error(
                "Unhandled exception: requestId={}, method={}, path={}",
                requestId,
                request.getMethod(),
                request.getRequestURI(),
                ex
        );

        return build(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "INTERNAL_SERVER_ERROR",
                "An unexpected error occurred",
                request
        );
    }

    // ==========================
    // Common Response Builder
    // ==========================

    private ResponseEntity<ErrorResponse> build(
            HttpStatus status,
            String error,
            String message,
            HttpServletRequest request) {

        ErrorResponse response = new ErrorResponse(
                status.value(),
                error,
                message,
                request.getRequestURI(),
                request.getHeader(REQUEST_ID),
                LocalDateTime.now()
        );

        return ResponseEntity
                .status(status)
                .body(response);
    }
}