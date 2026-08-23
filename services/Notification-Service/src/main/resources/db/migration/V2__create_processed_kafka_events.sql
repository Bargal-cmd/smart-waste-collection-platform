CREATE TABLE processed_kafka_events (
    id UUID PRIMARY KEY,
    event_id UUID NOT NULL UNIQUE,
    processed_at TIMESTAMP NOT NULL
);