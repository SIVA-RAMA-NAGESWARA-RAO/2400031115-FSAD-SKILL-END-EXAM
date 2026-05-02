-- Create the database
CREATE DATABASE IF NOT EXISTS fsadendexam;
USE fsadendexam;

-- Create the payment table
CREATE TABLE IF NOT EXISTS payment (
    id INT NOT NULL AUTO_INCREMENT,
    date DATE,
    name VARCHAR(255),
    status VARCHAR(255),
    PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
