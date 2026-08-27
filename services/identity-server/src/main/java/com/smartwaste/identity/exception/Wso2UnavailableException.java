package com.smartwaste.identity.exception;

public class Wso2UnavailableException extends RuntimeException {

    public Wso2UnavailableException(String message,
                                    Throwable cause) {
        super(message, cause);
    }
    public Wso2UnavailableException(String message) {
        super(message);
    }
}