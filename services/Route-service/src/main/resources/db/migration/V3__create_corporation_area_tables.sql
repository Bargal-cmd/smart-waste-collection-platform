CREATE TABLE municipal_corporation (
    id UUID PRIMARY KEY,
    corporation_code VARCHAR(50) NOT NULL UNIQUE,
    corporation_name VARCHAR(255) NOT NULL UNIQUE,
    active BOOLEAN NOT NULL,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL
);

CREATE TABLE area (
    id UUID PRIMARY KEY,
    area_code VARCHAR(50) NOT NULL UNIQUE,
    area_name VARCHAR(255) NOT NULL,
    corporation_id UUID NOT NULL,
    active BOOLEAN NOT NULL,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL,

    CONSTRAINT fk_area_corporation
        FOREIGN KEY (corporation_id)
        REFERENCES municipal_corporation(id)
);

CREATE INDEX idx_area_corporation_id
    ON area(corporation_id);

CREATE INDEX idx_area_active
    ON area(active);

ALTER TABLE route
ADD CONSTRAINT fk_route_area
FOREIGN KEY (area_id)
REFERENCES area(id);

CREATE INDEX idx_route_area_id
    ON route(area_id);