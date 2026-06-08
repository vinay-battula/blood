CREATE DATABASE blood_donor_db;
USE blood_donor_db;

CREATE TABLE donors (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    age INT NOT NULL,
    blood_type VARCHAR(5) NOT NULL,
    phone VARCHAR(10) NOT NULL UNIQUE,
    address VARCHAR(255) NOT NULL,
    registration_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_blood_type (blood_type),
    INDEX idx_name (name)
);

INSERT INTO donors (name, age, blood_type, phone, address) VALUES
('Rajesh Kumar', 28, 'O+', '9876543210', '123 Main St, Mumbai'),
('Priya Singh', 32, 'B+', '9876543211', '456 Oak Ave, Delhi'),
('Arjun Patel', 25, 'A+', '9876543212', '789 Pine Rd, Bangalore');