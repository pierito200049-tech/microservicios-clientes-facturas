USE facturas_db;
CREATE TABLE IF NOT EXISTS facturas (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  cliente_id BIGINT NOT NULL,
  concepto VARCHAR(150) NOT NULL,
  monto DECIMAL(10,2) NOT NULL,
  estado VARCHAR(30) NOT NULL
);
INSERT INTO facturas(cliente_id, concepto, monto, estado) VALUES
(1,'Servicio de mantenimiento',150.00,'PAGADA'),
(2,'Compra de repuestos',320.50,'PENDIENTE');
