-- Flyway Migration: V1
-- Purpose: Create 'employees' table with required fields and audit columns

CREATE TABLE IF NOT EXISTS employees (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,

    first_name VARCHAR(100) NOT NULL,
    last_name  VARCHAR(100) NOT NULL,

    email VARCHAR(150) NOT NULL UNIQUE,

    department VARCHAR(100),

    date_of_joining DATE,

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);


--✔ Creates schema
--✔ Matches the domain model
--✔ Includes audit fields (created_at, updated_at)
--✔ Flyway-compliant script