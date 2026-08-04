CREATE TABLE audit_logs (

    id UUID PRIMARY KEY,

    username VARCHAR(100) NOT NULL,

    action VARCHAR(100) NOT NULL,

    resource VARCHAR(100) NOT NULL,

    resource_id VARCHAR(100) NOT NULL,

    status VARCHAR(50) NOT NULL,

    ip_address VARCHAR(100),

    details VARCHAR(1000),

    created_at TIMESTAMP NOT NULL
);