CREATE TABLE route_geofence (
    route_id UUID NOT NULL,
    geofence_id UUID NOT NULL,

    CONSTRAINT pk_route_geofence
        PRIMARY KEY (route_id, geofence_id),

    CONSTRAINT fk_route_geofence_route
        FOREIGN KEY (route_id)
        REFERENCES route(id)
        ON DELETE CASCADE
);