CREATE TABLE total_calculation (
    id SERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL,
    vehicle_id BIGINT NOT NULL,
    from_to VARCHAR(255),
    trip_rate NUMERIC(10,2),
    diesel NUMERIC(10,2),
    diesel_rate NUMERIC(10,2),
    total_diesel NUMERIC(10,2),
    driver NUMERIC(10,2),
    maintenance NUMERIC(10,2),
    paper NUMERIC(10,2),
    grand_total NUMERIC(10,2),
    selected_date DATE,
    month INT,   -- month extracted from selected_date
    year INT,    -- year extracted from selected_date
    created_at TIMESTAMP DEFAULT NOW()
);
