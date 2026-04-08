-- Distribuidora Costa Azul: BD + tablas clientes y proveedores
-- Ejecutar: mysql -u root -p < scripts/setup_mysql.sql
-- (solo te pedirá la contraseña)

CREATE DATABASE IF NOT EXISTS distribuidora_costa_azul
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE distribuidora_costa_azul;

-- Tabla clientes (módulo Clientes)
CREATE TABLE IF NOT EXISTS clientes (
  codigo          VARCHAR(20)   NOT NULL,
  nombre_completo VARCHAR(150)  NOT NULL,
  direccion       VARCHAR(250)  NOT NULL,
  telefono        VARCHAR(20)   NOT NULL,
  PRIMARY KEY (codigo)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Tabla proveedores (módulo Proveedores)
CREATE TABLE IF NOT EXISTS proveedores (
  codigo       VARCHAR(20)   NOT NULL,
  razon_social VARCHAR(150)  NOT NULL,
  rfc          VARCHAR(13)   NOT NULL,
  telefono     VARCHAR(20)   NOT NULL,
  email        VARCHAR(100)  NOT NULL,
  PRIMARY KEY (codigo),
  UNIQUE KEY uk_rfc (rfc)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
