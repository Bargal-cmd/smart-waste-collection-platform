package com.smartwaste.tracking.exception;

public class LocationNotFoundException extends ResourceNotFoundException {

    public LocationNotFoundException(String message) {
        super(message);
    }
}