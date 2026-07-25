package com.smartwaste.driver.exception;

public class ResourceNotFoundException extends RuntimeException {

    /**
	 * 
	 */
	private static final long serialVersionUID = -3210475950340810827L;

	public ResourceNotFoundException(String message) {
        super(message);
    }
}