CREATE DATABASE academia;

USE academia;

CREATE TABLE alumnos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50),
    dni VARCHAR(20) UNIQUE,
    edad INT,
    nota DECIMAL(4,2)
);

CREATE TABLE profesores (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50),
    dni VARCHAR(20) UNIQUE,
    edad INT,
    sueldo DECIMAL(10,2)
);
