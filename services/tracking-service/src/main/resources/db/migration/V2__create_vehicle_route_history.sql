CREATE TABLE vehicle_route_history (
    id UUID PRIMARY KEY,
    vehicle_id UUID NOT NULL,
    route_id UUID NOT NULL,
    latitude DOUBLE PRECISION NOT NULL,
    longitude DOUBLE PRECISION NOT NULL,
    speed DOUBLE PRECISION,
    heading DOUBLE PRECISION,
    recorded_at TIMESTAMP NOT NULL
);

CREATE INDEX idx_vehicle_route_history_vehicle
    ON vehicle_route_history(vehicle_id);

CREATE INDEX idx_vehicle_route_history_route
    ON vehicle_route_history(route_id);

CREATE INDEX idx_vehicle_route_history_recorded_at
    ON vehicle_route_history(recorded_at);