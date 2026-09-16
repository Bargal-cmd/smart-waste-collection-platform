package com.smartwaste.common.kafka.enums;

public enum EventType {

    // Driver Events
    DRIVER_CREATED,
    DRIVER_UPDATED,
    DRIVER_DELETED,
    LICENSE_UPDATED,

    // Vehicle Events
    VEHICLE_CREATED,
    VEHICLE_UPDATED,
    VEHICLE_STATUS_CHANGED,
    VEHICLE_DELETED,

    // Assignment Events
    ASSIGNED,
    UNASSIGNED,

    // Route Events
    ROUTE_CREATED,
    ROUTE_UPDATED,
    ROUTE_DELETED,
    
    ROUTE_POINT_CREATED,
    ROUTE_POINT_DELETED,
    
    ROUTE_DEVIATION_DETECTED,

    // Vehicle Location
    LOCATION_UPDATED,

    // Notification Events
    NOTIFICATION_CREATED,
    NOTIFICATION_SENT,
    NOTIFICATION_FAILED,
    
 // Geofence Events

    GEOFENCE_CREATED,
    GEOFENCE_UPDATED,
    GEOFENCE_DELETED,

    GEOFENCE_ENTERED,
    GEOFENCE_EXITED,
}