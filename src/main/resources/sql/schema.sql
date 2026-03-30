-- 1) Create database
CREATE DATABASE IF NOT EXISTS student_db;

-- 2) Use database
USE student_db;

-- 3) Create students table
CREATE TABLE IF NOT EXISTS students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(120) NOT NULL UNIQUE,
    course VARCHAR(100) NOT NULL,
    marks DECIMAL(5,2) NOT NULL CHECK (marks >= 0 AND marks <= 100)
);

-- 4) Sample inserts
INSERT INTO students (name, email, course, marks) VALUES
('Aarav Sharma', 'aarav@example.com', 'Computer Science', 88.50),
('Maya Patel', 'maya@example.com', 'Electronics', 91.25),
('Rohan Verma', 'rohan@example.com', 'Mechanical', 76.00);
