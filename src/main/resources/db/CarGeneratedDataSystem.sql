DROP DATABASE IF EXISTS car_rental_system_db;
CREATE DATABASE car_rental_system_db
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE car_rental_system_db;

-- USERS
CREATE TABLE users (
                       id INT AUTO_INCREMENT PRIMARY KEY,
                       name VARCHAR(100) NOT NULL,
                       surname VARCHAR(100) NOT NULL,
                       email VARCHAR(100) UNIQUE NOT NULL,
                       phone VARCHAR(20) UNIQUE NOT NULL,
                       address TEXT,
                       password VARCHAR(255) NOT NULL,
                       birthday DATE,
                       social_id VARCHAR(255) UNIQUE,
                       provider VARCHAR(50),
                       created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- ADMINISTRATORS
CREATE TABLE administrators (
                                id INT AUTO_INCREMENT PRIMARY KEY,
                                name VARCHAR(100) NOT NULL,
                                surname VARCHAR(100) NOT NULL,
                                email VARCHAR(100) UNIQUE NOT NULL,
                                phone VARCHAR(20) UNIQUE NOT NULL,
                                address TEXT,
                                password VARCHAR(255) NOT NULL,
                                birthday DATE,
                                created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- CARS
CREATE TABLE cars (
                      id INT AUTO_INCREMENT PRIMARY KEY,
                      brand VARCHAR(50) NOT NULL,
                      model VARCHAR(50) NOT NULL,
                      year INT NOT NULL,
                      color VARCHAR(30),
                      price_per_day DECIMAL(10,2) NOT NULL,
                      is_available BOOLEAN DEFAULT TRUE,
                      created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- RENTAL HISTORY
CREATE TABLE rental_history (
                                id INT AUTO_INCREMENT PRIMARY KEY,
                                user_id INT NOT NULL,
                                car_id INT NOT NULL,
                                start_date DATE NOT NULL,
                                end_date DATE NOT NULL,
                                total_price DECIMAL(10,2),
                                status ENUM('PENDING','ACTIVE','COMPLETED','CANCELLED') DEFAULT 'PENDING',
                                created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                                FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
                                FOREIGN KEY (car_id) REFERENCES cars(id) ON DELETE CASCADE
);

-- REFRESH TOKENS
CREATE TABLE refresh_tokens (
                                id INT AUTO_INCREMENT PRIMARY KEY,
                                user_id INT NOT NULL,
                                token VARCHAR(255) NOT NULL,
                                created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                                FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
                                INDEX idx_user_token (user_id, token)
);
CREATE TABLE car (
                     id INT PRIMARY KEY AUTO_INCREMENT,
                     type VARCHAR(50),
                     price_per_day DECIMAL(10,2),
                     color VARCHAR(30),
                     brand VARCHAR(50),
                     volume INT,
                     capacity INT
);
CREATE TABLE images (
                        id INT AUTO_INCREMENT PRIMARY KEY,
                        car_id INT NOT NULL,
                        image_path VARCHAR(255),
                        FOREIGN KEY (car_id) REFERENCES car(id) ON DELETE CASCADE ON UPDATE CASCADE
);
INSERT INTO administrators (name, surname, email, phone, address, password, birthday)
VALUES (
           'Admin',
           'Adminov',
           'admin@admin.com',
           '+996700000000',
           'Bishkek, Kyrgyzstan',
           '$2a$12$KIX6h8W5vQf0ZcWlh2Wl.u1bVv/DxK7y5x0zPp5bG0IG6Xhbpe5y2',
           '1990-01-01'
       );
-- 1. Вставляем машину в таблицу car
INSERT INTO car (type, price_per_day, color, brand, volume, capacity)
VALUES ('Coupe', 50.00, 'Yellow', 'Chevrolet', 1.8, 5, 2023);

-- 2. Получаем ID последней вставленной машины
SET @car_id = LAST_INSERT_ID();

-- 3. Вставляем картинку для этой машины
INSERT INTO images (car_id, image_path)
VALUES (@car_id, 'C:\\Users\\kiris\\Downloads\\maxresdefault.jpg');


