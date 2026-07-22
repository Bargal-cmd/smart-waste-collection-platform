package com.smartwaste.vehicle.exception;

public class ResourceNotFoundException extends RuntimeException {

    /**
	 * 
	 */
	private static final long serialVersionUID = -6203145677594735386L;

	public ResourceNotFoundException(String message) {
        super(message);
    }
}