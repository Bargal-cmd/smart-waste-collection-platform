CREATE TABLE route_points (
    id UUID PRIMARY KEY,
    route_id UUID NOT NULL,
    sequence INTEGER NOT NULL,
    latitude DOUBLE PRECISION NOT NULL,
    longitude DOUBLE PRECISION NOT NULL,

    CONSTRAINT uq_route_point_sequence
        UNIQUE (route_id, sequence)
);

CREATE INDEX idx_route_points_route_id
    ON route_points(route_id);