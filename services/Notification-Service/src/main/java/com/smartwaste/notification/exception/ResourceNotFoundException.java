package com.smartwaste.notification.exception;

public class ResourceNotFoundException extends RuntimeException {

    /**
	 * 
	 */
	private static final long serialVersionUID = -3210475950340810827L;

	public ResourceNotFoundException(String message) {
        super(message);
    }
}