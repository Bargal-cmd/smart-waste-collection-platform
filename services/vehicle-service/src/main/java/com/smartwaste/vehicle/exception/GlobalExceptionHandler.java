package com.smartwaste.vehicle.exception;

import java.time.LocalDateTime;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final String REQUEST_ID = "X-Request-ID";

    private static final Logger log =
            LoggerFactory.getLogger(GlobalExceptionHandler.class);

    // ==========================
    // 404 - Resource Not Found
    // ==========================

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleResourceNotFound(
            ResourceNotFoundException ex,
            HttpServletRequest request) {

        ErrorResponse response = buildErrorResponse(
                HttpStatus.NOT_FOUND,
                "RESOURCE_NOT_FOUND",
                ex.getMessage(),
                request
        );

        log.warn(
                "Resource not found: requestId={}, path={}, message={}",
                request.getHeader(REQUEST_ID),
                request.getRequestURI(),
                ex.getMessage()
        );

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(response);
    }

    // ==========================
    // 409 - Duplicate Resource
    // ==========================

    @ExceptionHandler(DuplicateResourceException.class)
    public ResponseEntity<ErrorResponse> handleDuplicateResource(
            DuplicateResourceException ex,
            HttpServletRequest request) {

        ErrorResponse response = buildErrorResponse(
                HttpStatus.CONFLICT,
                "DUPLICATE_RESOURCE",
                ex.getMessage(),
                request
        );

        log.warn(
                "Duplicate resource: requestId={}, path={}, message={}",
                request.getHeader(REQUEST_ID),
                request.getRequestURI(),
                ex.getMessage()
        );

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(response);
    }

    // ==========================
    // 400 - Invalid Status Transition
    // ==========================

    @ExceptionHandler(InvalidVehicleStatusTransitionException.class)
    public ResponseEntity<ErrorResponse> handleInvalidStatusTransition(
            InvalidVehicleStatusTransitionException ex,
            HttpServletRequest request) {

        ErrorResponse response = buildErrorResponse(
                HttpStatus.BAD_REQUEST,
                "INVALID_STATUS_TRANSITION",
                ex.getMessage(),
                request
        );

        log.warn(
                "Invalid vehicle status transition: requestId={}, path={}, message={}",
                request.getHeader(REQUEST_ID),
                request.getRequestURI(),
                ex.getMessage()
        );

        return ResponseEntity
                .badRequest()
                .body(response);
    }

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
                .findFirst()
                .orElse("Validation failed");

        ErrorResponse response = buildErrorResponse(
                HttpStatus.BAD_REQUEST,
                "VALIDATION_ERROR",
                message,
                request
        );

        log.warn(
                "Validation failed: requestId={}, path={}, message={}",
                request.getHeader(REQUEST_ID),
                request.getRequestURI(),
                message
        );

        return ResponseEntity
                .badRequest()
                .body(response);
    }

    // ==========================
    // 400 - Illegal Argument
    // ==========================

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> handleIllegalArgument(
            IllegalArgumentException ex,
            HttpServletRequest request) {

        ErrorResponse response = buildErrorResponse(
                HttpStatus.BAD_REQUEST,
                "INVALID_ARGUMENT",
                ex.getMessage(),
                request
        );

        log.warn(
                "Invalid argument: requestId={}, path={}, message={}",
                request.getHeader(REQUEST_ID),
                request.getRequestURI(),
                ex.getMessage()
        );

        return ResponseEntity
                .badRequest()
                .body(response);
    }

    // ==========================
    // 409 - Database Constraint
    // ==========================

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErrorResponse> handleDataIntegrityViolation(
            DataIntegrityViolationException ex,
            HttpServletRequest request) {

        ErrorResponse response = buildErrorResponse(
                HttpStatus.CONFLICT,
                "DATA_INTEGRITY_VIOLATION",
                "The requested operation violates a database constraint",
                request
        );

        log.error(
                "Database constraint violation: requestId={}, method={}, path={}",
                request.getHeader(REQUEST_ID),
                request.getMethod(),
                request.getRequestURI(),
                ex
        );

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(response);
    }

    // ==========================
    // 500 - Unexpected Error
    // ==========================

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(
            Exception ex,
            HttpServletRequest request) {

        ErrorResponse response = buildErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "INTERNAL_SERVER_ERROR",
                "An unexpected error occurred",
                request
        );

        /*
         * Log complete exception and stack trace.
         * Internal details are NOT exposed to the client.
         */
        log.error(
                "Unhandled exception: requestId={}, method={}, path={}",
                request.getHeader(REQUEST_ID),
                request.getMethod(),
                request.getRequestURI(),
                ex
        );

        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(response);
    }

    // ==========================
    // Error Response Builder
    // ==========================

    private ErrorResponse buildErrorResponse(
            HttpStatus status,
            String error,
            String message,
            HttpServletRequest request) {

        return ErrorResponse.builder()
                .status(status.value())
                .error(error)
                .message(message)
                .path(request.getRequestURI())
                .requestId(request.getHeader(REQUEST_ID))
                .timestamp(LocalDateTime.now())
                .build();
    }
}