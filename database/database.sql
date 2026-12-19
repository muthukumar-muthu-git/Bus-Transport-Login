CREATE DATABASE IF NOT EXISTS bus_transport;

USE bus_transport;

CREATE TABLE IF NOT EXISTS passengers (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL
);

SELECT id, name, email FROM bus_transport.passengers;