package com.smartwaste.common.kafka.constants;

public final class KafkaTopics {

    private KafkaTopics() {
    }

    public static final String DRIVER_EVENTS = "driver-events";

    public static final String VEHICLE_EVENTS = "vehicle-events";

    public static final String ASSIGNMENT_EVENTS = "assignment-events";

    public static final String VEHICLE_LOCATION = "vehicle-location";

    public static final String VEHICLE_LOCATION_UPDATED = "vehicle-location-updated";

    public static final String ROUTE_EVENTS = "route-events";

    public static final String NOTIFICATION_EVENTS = "notification-events";
    
    public static final String VEHICLE_LOCATION_DLT = "vehicle-location-dlt";
    public static final String GEOFENCE_EVENTS = "geofence-events";
    public static final String TRACKING_GEOFENCE = "tracking-geofence";
    public static final String GEOFENCE_TRANSITION_EVENTS ="geofence-transition-events";

	public static final String GEOFENCE_TRANSITION_EVENTS_DLT = "geofence-transition-events-dlt";
	public static final String ROUTE_GEOFENCE_EVENTS = "route-geofence-events";
	public static final String ROUTE_DEVIATION_EVENTS = "route-deviation-events";
	public static final String ROUTE_POINT_EVENTS = "route-point-events";
}