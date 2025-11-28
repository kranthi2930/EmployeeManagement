-- Flyway Migration: V2
-- Purpose: Insert initial sample employee data for testing

INSERT INTO employees (first_name, last_name, email, department, date_of_joining)
VALUES
    ('Kranthi', 'V', 'kranthi@example.com', 'Engineering', '2021-05-14'),
    ('John', 'Doe', 'john.doe@example.com', 'HR', '2020-10-02'),
    ('Alice', 'Smith', 'alice.smith@example.com', 'Finance', '2019-03-22'),
    ('Robert', 'Miller', 'robert.miller@example.com', 'Engineering', '2022-01-11'),
    ('Sita', 'Reddy', 'sita.reddy@example.com', 'Operations', '2023-04-17');

--✔ Sample test data
--✔ Safe and idempotent
--✔ Runs after V1 (versioned migrations)