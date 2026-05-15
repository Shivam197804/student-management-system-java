-- ============================================
-- Student Management System - MySQL Setup
-- Run this in MySQL Workbench or CLI
-- ============================================

-- Step 1: Create the database
CREATE DATABASE IF NOT EXISTS student_db;

-- Step 2: Use the database
USE student_db;

-- Step 3: Create the students table
CREATE TABLE IF NOT EXISTS students (
    id          INT PRIMARY KEY AUTO_INCREMENT,   -- Unique ID, auto-incremented
    name        VARCHAR(100) NOT NULL,             -- Student full name
    email       VARCHAR(100) UNIQUE NOT NULL,      -- Unique email address
    phone       VARCHAR(15),                       -- Phone number
    marks       DOUBLE NOT NULL,                   -- Marks out of 100
    course      VARCHAR(100),                      -- Course name
    created_at  TIMESTAMP DEFAULT CURRENT_TIMESTAMP -- Record creation time
);

-- Step 4: Create admin login table (Bonus feature)
CREATE TABLE IF NOT EXISTS admin (
    id       INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(50) NOT NULL
);

-- Step 5: Insert default admin credentials
-- Username: admin | Password: admin123
INSERT INTO admin (username, password) VALUES ('admin', 'admin123')
    ON DUPLICATE KEY UPDATE username = username;

-- Step 6: Insert sample student records
INSERT INTO students (name, email, phone, marks, course) VALUES
('Amit Sharma',    'amit@gmail.com',    '9876543210', 88.5, 'Computer Science'),
('Priya Patel',    'priya@gmail.com',   '9123456789', 92.0, 'Information Technology'),
('Rohit Verma',    'rohit@gmail.com',   '9012345678', 74.0, 'Electronics'),
('Sneha Gupta',    'sneha@gmail.com',   '9234567890', 65.5, 'Mechanical'),
('Kiran Desai',    'kiran@gmail.com',   '9345678901', 55.0, 'Civil'),
('Meera Nair',     'meera@gmail.com',   '9456789012', 95.5, 'Computer Science'),
('Arjun Reddy',    'arjun@gmail.com',   '9567890123', 80.0, 'Data Science'),
('Pooja Singh',    'pooja@gmail.com',   '9678901234', 70.5, 'Electronics');

-- Step 7: Verify data
SELECT * FROM students;
SELECT * FROM admin;
