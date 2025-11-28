-- Flyway Migration: V3
-- Purpose: Add 'salary' column to employees table and populate values

-- 1. Add new column 'salary'
ALTER TABLE employees
    ADD COLUMN salary DECIMAL(15,2) DEFAULT 0.00 NOT NULL;

-- 2. Populate salary for existing sample employees
UPDATE employees SET salary = 85000.00 WHERE email = 'kranthi@example.com';
UPDATE employees SET salary = 50000.00 WHERE email = 'john.doe@example.com';
UPDATE employees SET salary = 62000.00 WHERE email = 'alice.smith@example.com';
UPDATE employees SET salary = 78000.00 WHERE email = 'robert.miller@example.com';
UPDATE employees SET salary = 54000.00 WHERE email = 'sita.reddy@example.com';



--Column details:

--DECIMAL(15,2) is preferred for salaries (accurate for money).
--Default is 0.00 to avoid null issues.
--NOT NULL ensures consistent data integrity.
