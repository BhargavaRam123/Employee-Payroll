-- Employee Payroll Database Setup Script
-- Run this script in MySQL to set up the database

-- Create the database
CREATE DATABASE IF NOT EXISTS employee_payroll_db;

-- Use the database
USE employee_payroll_db;

-- The application will auto-create the table using Hibernate's hbm2ddl.auto=update
-- However, if you want to create it manually, use the following:

/*
CREATE TABLE IF NOT EXISTS employees (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    phone_number VARCHAR(20),
    hire_date DATE NOT NULL,
    job_title VARCHAR(50) NOT NULL,
    salary DECIMAL(10, 2) NOT NULL,
    department VARCHAR(50),
    INDEX idx_department (department),
    INDEX idx_email (email)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
*/

-- Sample data (optional - the application will insert data when running)
/*
INSERT INTO employees (first_name, last_name, email, phone_number, hire_date, job_title, salary, department)
VALUES
    ('John', 'Doe', 'john.doe@company.com', '123-456-7890', '2023-01-15', 'Software Engineer', 75000.00, 'IT'),
    ('Jane', 'Smith', 'jane.smith@company.com', '123-456-7891', '2023-03-20', 'Senior Developer', 95000.00, 'IT'),
    ('Bob', 'Johnson', 'bob.johnson@company.com', '123-456-7892', '2023-02-10', 'HR Manager', 65000.00, 'HR'),
    ('Alice', 'Williams', 'alice.williams@company.com', '123-456-7893', '2023-04-05', 'Marketing Manager', 70000.00, 'Marketing'),
    ('Charlie', 'Brown', 'charlie.brown@company.com', '123-456-7894', '2023-05-12', 'Financial Analyst', 68000.00, 'Finance');
*/

-- Verify the database and table
SHOW DATABASES;
SHOW TABLES;
-- DESCRIBE employees;
-- SELECT * FROM employees;

