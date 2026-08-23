package com.smartwaste.tracking.exception;

public class ResourceNotFoundException extends RuntimeException {

    /**
	 * 
	 */
	private static final long serialVersionUID = -8543398681555733943L;

	public ResourceNotFoundException(String message) {
        super(message);
    }
}