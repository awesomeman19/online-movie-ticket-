CREATE TABLE shows(
 id SERIAL PRIMARY KEY,
 theatre VARCHAR(100),
 movie VARCHAR(100),
 start_time TIMESTAMP,
 base_price NUMERIC,
 version BIGINT
);

CREATE TABLE bookings(
 id SERIAL PRIMARY KEY,
 show_id BIGINT,
 seat_count INT,
 total_price NUMERIC
);

INSERT INTO shows(theatre,movie,start_time,base_price,version)
VALUES ('PVR Delhi','Inception','2026-01-01 14:00:00',300,0);
