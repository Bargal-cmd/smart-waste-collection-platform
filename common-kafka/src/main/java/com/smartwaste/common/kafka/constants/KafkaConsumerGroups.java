package com.smartwaste.common.kafka.constants;

public final class KafkaConsumerGroups {

    private KafkaConsumerGroups() {
    }

    public static final String NOTIFICATION ="notification-group";

    public static final String NOTIFICATION_DLT ="notification-dlt-group";
    
    public static final String TRACKING_GEOFENCE = "tracking-geofence";
    
    public static final String NOTIFICATION_GEOFENCE ="notification-geofence";
    
    public static final String TRACKING_ROUTE = "tracking-route";
    
    public static final String TRACKING_ROUTE_GEOFENCE ="tracking-route-geofence";
    
    public static final String TRACKING_ROUTE_POINT = "tracking-route-point";
    
    public static final String NOTIFICATION_ROUTE_DEVIATION = "notification-route-deviation";
}