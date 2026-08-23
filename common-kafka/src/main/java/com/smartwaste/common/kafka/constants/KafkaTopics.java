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
    
}