-- Student Management System Database Setup

-- Create database
CREATE DATABASE IF NOT EXISTS student_db;

-- Use the database
USE student_db;

-- Create students table
CREATE TABLE IF NOT EXISTS students (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    course VARCHAR(100) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Insert sample data
INSERT INTO students (name, email, course) VALUES
('John Doe', 'john.doe@email.com', 'Computer Science'),
('Jane Smith', 'jane.smith@email.com', 'Mathematics'),
('Mike Johnson', 'mike.johnson@email.com', 'Physics'),
('Sarah Wilson', 'sarah.wilson@email.com', 'Chemistry');

-- Show all students
SELECT * FROM students;
