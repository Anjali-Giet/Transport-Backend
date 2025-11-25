CREATE TABLE vehicles (
    id SERIAL PRIMARY KEY,
    user_id Long NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    vehicle_no VARCHAR(50) NOT NULL,
    created_at TIMESTAMP DEFAULT NOW()
);
