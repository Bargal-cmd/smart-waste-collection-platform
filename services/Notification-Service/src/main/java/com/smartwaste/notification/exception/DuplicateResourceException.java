package com.smartwaste.notification.exception;

public class DuplicateResourceException extends RuntimeException {

    /**
	 * 
	 */
	private static final long serialVersionUID = -921556972101419170L;

	public DuplicateResourceException(String message) {
        super(message);
    }
}