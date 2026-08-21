package com.smartwaste.tracking.exception;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@AllArgsConstructor
public class ErrorResponse {

    private int status;

    private String error;

    private String message;

    private String path;
    
    private String requestId;

    private LocalDateTime timestamp;
}