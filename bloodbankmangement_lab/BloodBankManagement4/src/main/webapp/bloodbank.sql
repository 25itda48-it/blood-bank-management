CREATE DATABASE bloodbank;

USE bloodbank;

CREATE TABLE bloodbank_users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    blood_group VARCHAR(5),
    last_donation DATE,
    city VARCHAR(50),
    phone VARCHAR(15),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

INSERT INTO bloodbank_users
(username, password, email, blood_group, last_donation, city, phone)
VALUES
('donor1', '12345', 'donor1@gmail.com', 'O+', '2026-01-15', 'Coimbatore', '9876543210');

INSERT INTO bloodbank_users
(username, password, email, blood_group, last_donation, city, phone)
VALUES
('donor2', '12345', 'donor2@gmail.com', 'A+', '2026-02-10', 'Chennai', '9876543211');

SELECT * FROM bloodbank_users;