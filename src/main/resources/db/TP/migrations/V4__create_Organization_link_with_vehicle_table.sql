CREATE TABLE organization_link_with_vehicle (
    id SERIAL PRIMARY KEY,
    user_id BIGINT REFERENCES users(id),
    vehicle_id BIGINT REFERENCES vehicles(id),
    organization_name VARCHAR(255),
    created_at TIMESTAMP DEFAULT NOW()
);

