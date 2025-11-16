-- Esquema del TFI (Producto / Código de Barras)
-- Crea la base y las tablas desde cero de forma segura.

CREATE DATABASE IF NOT EXISTS tfi_producto;
USE tfi_producto;

SET FOREIGN_KEY_CHECKS = 0;
DROP TABLE IF EXISTS producto;
DROP TABLE IF EXISTS codigo_barras;
SET FOREIGN_KEY_CHECKS = 1;

CREATE TABLE codigo_barras (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  tipo ENUM('EAN13','EAN8','UPC') NOT NULL,
  valor VARCHAR(20) NOT NULL UNIQUE,
  fecha_asignacion DATE,
  observaciones VARCHAR(255),
  eliminado BOOLEAN DEFAULT FALSE
);

CREATE TABLE producto (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  nombre VARCHAR(120) NOT NULL,
  marca VARCHAR(80),
  categoria VARCHAR(80),
  precio DECIMAL(10,2) NOT NULL CHECK (precio >= 0.00),
  peso DECIMAL(10,3),
  eliminado BOOLEAN DEFAULT FALSE,
  codigo_barras_id BIGINT UNIQUE,
  FOREIGN KEY (codigo_barras_id) REFERENCES codigo_barras(id)
);
