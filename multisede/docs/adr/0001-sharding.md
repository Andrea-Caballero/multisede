# ADR 0001 – Sharding por tienda

## Estado
Aceptado

## Contexto
Se decide shard lógico por `storeId`, representado a nivel de dominio
mediante un enum Store

Se espera alto volumen de lecturas y escrituras por tienda, y se requiere
aislar fallos entre sedes.

## Decisión
La aplicación define un sharding **lógico** por tienda (`storeId`).

En esta versión, el sharding se representa a nivel de diseño y dominio,
dejando preparada la arquitectura para una futura implementación
de múltiples datasources por tienda.

Cada tienda tendrá su propia base de datos:
- inventory_bogota
- inventory_cali
- inventory_medellin

La aplicación decidirá a qué base conectarse según la tienda.

## Alternativas consideradas

1. Sharding por `skuId`
    - Requiere fan-out para operaciones de una tienda
    - Mayor complejidad en ventas e inventario

2. Una sola base de datos compartida
    - Riesgo de contención
    - Fallos impactan a todas las sedes

## Consecuencias
### Positivas
- Aislamiento de fallos por tienda
- Mejor rendimiento local
- Escalabilidad independiente

### Negativas
- Consultas globales requieren fan-out entre bases
- Rebalanceo costoso si se agregan nuevas tiendas físicas
