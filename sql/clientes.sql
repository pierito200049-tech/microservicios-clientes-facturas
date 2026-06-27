USE clientes_db;
CREATE TABLE IF NOT EXISTS clientes (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  nombre VARCHAR(120) NOT NULL,
  correo VARCHAR(120) NOT NULL,
  telefono VARCHAR(20) NOT NULL
);
INSERT INTO clientes(nombre, correo, telefono) VALUES
('Carlos Suarez','carlos@email.com','999111222'),
('Ana Torres','ana@email.com','988777666'),
('Luis Ramos','luis@email.com','977333444');
