CREATE TABLE trip_details (
    id SERIAL PRIMARY KEY,
    user_id BIGINT REFERENCES users(id),
    vehicle_id BIGINT REFERENCES vehicles(id),
    from_to VARCHAR(255),
    trip_rate NUMERIC(10,2),
    driver_rate NUMERIC(10,2),
    created_at TIMESTAMP DEFAULT NOW()
);

