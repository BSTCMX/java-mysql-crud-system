-- Base de datos: distribuidora_costa_azul
-- Tabla clientes: codigo (PK), nombre_completo, direccion, telefono

CREATE DATABASE IF NOT EXISTS distribuidora_costa_azul
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE distribuidora_costa_azul;

CREATE TABLE IF NOT EXISTS clientes (
  codigo          VARCHAR(20)   NOT NULL,
  nombre_completo VARCHAR(150)  NOT NULL,
  direccion       VARCHAR(250)  NOT NULL,
  telefono        VARCHAR(20)   NOT NULL,
  PRIMARY KEY (codigo)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
