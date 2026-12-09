CREATE DATABASE IF NOT EXISTS inventory_lab;

USE inventory_lab;

CREATE TABLE IF NOT EXISTS product (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    available_stock INT NOT NULL,
    version BIGINT NOT NULL DEFAULT 0
);

INSERT INTO product (id, name, available_stock, version) VALUES
    (101, 'Laptop', 10, 0),
    (102, 'Mobile', 20, 0),
    (103, 'Keyboard', 15, 0)
ON DUPLICATE KEY UPDATE
    name = VALUES(name),
    available_stock = VALUES(available_stock),
    version = VALUES(version);
