CREATE TABLE route (

    id UUID PRIMARY KEY,

    route_code VARCHAR(50) NOT NULL UNIQUE,

    route_name VARCHAR(100) NOT NULL,

    start_location VARCHAR(255) NOT NULL,

    end_location VARCHAR(255) NOT NULL,

    total_distance DOUBLE PRECISION NOT NULL,

    estimated_duration INTEGER NOT NULL,
    
    area_id UUID NOT NULL,

    assigned_vehicle_id UUID,

    status VARCHAR(30) NOT NULL,

    created_at TIMESTAMP NOT NULL,

    updated_at TIMESTAMP NOT NULL

);