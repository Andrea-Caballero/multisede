# Sistema de Inventario Multisede

## Descripción
Multisede Inventory  es una API REST para la gestión de inventario y ventas en múltiples sedes, 
diseñada bajo principios de Arquitectura Hexagonal (Ports & Adapters) y aplicando buenas prácticas de diseño backend.
El sistema garantiza aislamiento de datos por tienda, 
consistencia transaccional y reglas de negocio claras para el manejo de stock y ventas

## Tecnologías
- Java 17
- Spring Boot
- Spring Data JPA
- MySQL
- Gradle
- Redis (cache)
- Lombok
- Spring Boot Actuator (monitoring)
- Prometheus (monitoring)

## Arquitectura
El proyecto implementa Arquitectura Hexagonal, separando responsabilidades en tres capas principales:

- domain        → Entidades y reglas de negocio
- application   → Casos de uso (Commands & Queries)
- infrastructure → REST Controllers, JPA, configuración, cache


### Patrones aplicados:
- Ports & Adapters
- CQRS (Commands / Queries separados)
- DTOs para entrada/salida

## Reglas de negocio
- Un inventario se identifica por SKU y store
- El stock no puede ser negativo
- No se permite vender más unidades que las disponibles en stock
- Cada tienda tiene su propia base de datos (sharding lógico por tienda)
- Las ventas calculan el total como:
  cantidad * precio unitario
  Las operaciones son atómicas por tienda- Las operaciones de inventario y ventas son atómicas por tienda
- Se validan todas las entradas para evitar inconsistencias
- Se manejan errores específicos:
   - inventario no encontrado
   - stock insuficiente 
- Uso de DTOs para desacoplar dominio y API REST

### Estrategia de partición de datos
Se implementa sharding lógico por tienda, donde cada sede tiene su propia base de datos:
- inventory_bogota
- inventory_cali
- inventory_medellin
Esto permite
- aislamiento total de datos por tienda
- escalabilidad horizontal al agregar nuevas tiendas
- Reducción de contención.
  Documentado en:
- ADR-0001 – Database Sharding by Store
## Endpoints principales

### Crear inventario
POST /inventory
```json
{
  "store": "BOGOTA",
  "skuId": "SKU123",
  "stock": 10,
  "price": 15000
}
```
### Consultar inventario
GET /inventory/{store}/{skuId}

Ejemplo:
GET /inventory/BOGOTA/SKU123

### Consultar lista de inventarios
GET /inventory/{skuId}

Ejemplo:
GET /inventory/SKU123

### Ajustar stock
PATCH /inventory/{store}/{skuId}/stock

```json
{
  "stock": -2
}
```
### Registrar venta
POST /ventas

```json
{
  "store": "BOGOTA",
  "skuId": "SKU123",
  "quantity": 3
}
```

## Manejo de errores
- 404 Not Found: Inventario no encontrado
- 400 Bad Request: Datos inválidos
- 500 Internal Server Error: Errores inesperados
- 409 Stock insuficiente 

## Cómo ejecutar el proyecto
1. Crear las bases de datos MySQL por tienda:
   - inventory_bogota
   - inventory_cali
   - inventory_medellin

Configurar credenciales en application.yml

Ejecutar la aplicación:

./gradlew bootRun

La API quedará disponible en:

http://localhost:8080

## 📐 Decisiones de arquitectura

Las decisiones arquitectónicas están documentadas mediante ADR:

- ADR-0001 – Sharding por tienda
- (Extensible para futuras decisiones)

### Cache Layer (Redis)

Se utiliza Redis para cachear consultas de inventario.
Si Redis no está disponible, puede deshabilitarse:

spring:
  cache:
     type: none
Patrón aplicado: Cache Aside

## Estado del proyecto

- ✔ Arquitectura Hexagonal implementada
- ✔ CQRS aplicado
- ✔ Validaciones y reglas de negocio
- ✔ Sharding documentado
- ✔ Cache Redis integrado
- ✔ Manejo estructurado de excepciones
- ✔ Observabilidad configurada
- ✔ Proyecto listo para producción básica

### Observability & Reliability

- El sistema incluye:
- Spring Boot Actuator
- Métricas exportables (Prometheus compatible)
- Simulación de caída de base de datos
- Medición de MTTR

### MTTR (Mean Time To Recovery)

- Simulación: docker stop mysql_tienda
- Detección: métrica up (Prometheus)
- Recuperación: docker start mysql_tienda
- MTTR observado: ~2 minutos
- Objetivo (< 30 min): ✅ Cumplido


