-- Initialize database with proper settings
CREATE DATABASE IF NOT EXISTS coupang CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE coupang;

-- Create tables (JPA will create these automatically, but this is for reference)
-- Products table
-- CREATE TABLE IF NOT EXISTS products (
--     id BIGINT AUTO_INCREMENT PRIMARY KEY,
--     name VARCHAR(255) NOT NULL,
--     description TEXT,
--     price INT NOT NULL,
--     rating DOUBLE NOT NULL,
--     category VARCHAR(255) NOT NULL,
--     created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
--     updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
-- );

-- Users table  
-- CREATE TABLE IF NOT EXISTS users (
--     id BIGINT AUTO_INCREMENT PRIMARY KEY,
--     name VARCHAR(255) NOT NULL,
--     age INT,
--     is_active BOOLEAN NOT NULL DEFAULT true,
--     created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
--     updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
-- );

-- Sample data (optional)
-- INSERT INTO products (name, description, price, rating, category) VALUES
-- ('Sample Product 1', 'This is a sample product description', 29900, 4.5, 'Electronics'),
-- ('Sample Product 2', 'Another sample product', 15000, 3.8, 'Books');

-- INSERT INTO users (name, age, is_active) VALUES
-- ('John Doe', 30, true),
-- ('Jane Smith', 25, true);