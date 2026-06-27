# Microservicios Clientes y Facturas - IntelliJ IDEA

Proyecto de ejemplo para el curso de Desarrollo de Servicios Web 2.

## Cumple con:
1. Base de datos MySQL.
2. MapStruct para convertir Entity a DTO.
3. Swagger en cada microservicio.
4. Comunicación entre 2 servicios con OpenFeign.
5. Dockerización completa con Docker Compose.

## Microservicios
- cliente-service: puerto 8081, base clientes_db.
- factura-service: puerto 8082, base facturas_db.

## Ejecutar con Docker
```bash
docker compose up --build
```

## Swagger
- http://localhost:8081/swagger-ui.html
- http://localhost:8082/swagger-ui.html

## Pruebas en Postman
### Listar clientes
GET http://localhost:8081/api/clientes

### Crear cliente
POST http://localhost:8081/api/clientes
Body JSON:
```json
{"nombre":"Maria Lopez","correo":"maria@email.com","telefono":"955444333"}
```

### Listar facturas
GET http://localhost:8082/api/facturas

### Crear factura
POST http://localhost:8082/api/facturas
Body JSON:
```json
{"clienteId":1,"concepto":"Instalacion de software","monto":180.00,"estado":"PENDIENTE"}
```

### Ver factura con datos del cliente
GET http://localhost:8082/api/facturas/1/detalle

## Abrir en IntelliJ
1. Abrir IntelliJ IDEA.
2. File > Open.
3. Seleccionar la carpeta `microservicios_clientes_facturas`.
4. Esperar que Maven descargue dependencias.
5. Ejecutar primero `ClienteServiceApplication` y luego `FacturaServiceApplication`.
6. Tener MySQL levantado con Docker Compose o configurar tus bases locales.
