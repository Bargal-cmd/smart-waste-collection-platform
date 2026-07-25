CREATE TABLE drivers
(
    id UUID PRIMARY KEY,

    first_name VARCHAR(100) NOT NULL,

    last_name VARCHAR(100) NOT NULL,

    phone_number VARCHAR(15) NOT NULL UNIQUE,

    license_number VARCHAR(50) NOT NULL UNIQUE,

    license_type VARCHAR(30) NOT NULL,

    status VARCHAR(30) NOT NULL,

    license_expiry_date DATE NOT NULL,

    created_at TIMESTAMP NOT NULL,

    updated_at TIMESTAMP NOT NULL
);

CREATE INDEX idx_driver_phone
ON drivers(phone_number);

CREATE INDEX idx_driver_license
ON drivers(license_number);

CREATE INDEX idx_driver_status
ON drivers(status);