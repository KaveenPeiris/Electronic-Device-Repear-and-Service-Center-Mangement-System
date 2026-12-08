CREATE DATABASE IF NOT EXISTS retech_service_management_system;
USE retech_service_management_system;

CREATE TABLE IF NOT EXISTS users(
user_id INT AUTO_INCREMENT PRIMARY KEY,
username VARCHAR(50) NOT NULL UNIQUE,
password VARCHAR(255) NOT NULL

) ;

INSERT INTO users(username,password)
VALUES("admin","1234");