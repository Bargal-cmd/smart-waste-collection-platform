CREATE TABLE driver_assignment (

    id UUID PRIMARY KEY,

    driver_id UUID NOT NULL,

    vehicle_id UUID NOT NULL,

    status VARCHAR(30) NOT NULL,

    assigned_at TIMESTAMP NOT NULL,

    unassigned_at TIMESTAMP,

    created_at TIMESTAMP NOT NULL,

    updated_at TIMESTAMP NOT NULL
);