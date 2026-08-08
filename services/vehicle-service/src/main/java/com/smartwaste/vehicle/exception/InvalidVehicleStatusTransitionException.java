package com.smartwaste.vehicle.exception;

public class InvalidVehicleStatusTransitionException
        extends RuntimeException {

    /**
	     * 
	     */
	    private static final long serialVersionUID = 913831773448976674L;

	public InvalidVehicleStatusTransitionException(String message) {
        super(message);
    }
}