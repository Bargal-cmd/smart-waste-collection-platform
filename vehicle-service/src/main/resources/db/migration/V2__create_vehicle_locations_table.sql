CREATE TABLE vehicle_locations (

    id UUID PRIMARY KEY,

    vehicle_id UUID NOT NULL,

    latitude DOUBLE PRECISION NOT NULL,

    longitude DOUBLE PRECISION NOT NULL,

    speed DOUBLE PRECISION NOT NULL,

    heading DOUBLE PRECISION NOT NULL,

    recorded_at TIMESTAMP NOT NULL

);
CREATE INDEX idx_vehicle_location_vehicle_id
ON vehicle_locations(vehicle_id);

CREATE INDEX idx_vehicle_location_recorded_at
ON vehicle_locations(recorded_at);

CREATE INDEX idx_vehicle_location_vehicle_recorded
ON vehicle_locations(vehicle_id, recorded_at DESC);