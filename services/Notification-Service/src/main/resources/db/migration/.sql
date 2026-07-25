CREATE TABLE notifications (

    id UUID PRIMARY KEY,

    title VARCHAR(255) NOT NULL,

    message TEXT NOT NULL,

    type VARCHAR(50) NOT NULL,

    status VARCHAR(50) NOT NULL,

    recipient_id UUID,

    created_at TIMESTAMP NOT NULL,

    read_at TIMESTAMP
);