CREATE TABLE vehicle_location (

    id UUID PRIMARY KEY,

    vehicle_id UUID NOT NULL,

    latitude DOUBLE PRECISION NOT NULL,

    longitude DOUBLE PRECISION NOT NULL,

    speed DOUBLE PRECISION,

    heading DOUBLE PRECISION,

    location_time TIMESTAMP NOT NULL,

    created_at TIMESTAMP NOT NULL,

    updated_at TIMESTAMP NOT NULL
);

CREATE INDEX idx_vehicle_location_vehicle
ON vehicle_location(vehicle_id);

CREATE INDEX idx_vehicle_location_time
ON vehicle_location(location_time);