CREATE TABLE vehicle (
    id UUID PRIMARY KEY,
    vehicle_number VARCHAR(20) NOT NULL UNIQUE,
    vehicle_type VARCHAR(50) NOT NULL,
    status VARCHAR(20) NOT NULL,
    driver_id UUID,
    created_at TIMESTAMP,
    updated_at TIMESTAMP
);