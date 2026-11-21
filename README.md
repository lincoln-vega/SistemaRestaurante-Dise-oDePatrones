# Sistema de Gestión de Pedidos - Cadena de Restaurantes

Plataforma centralizada en **Java** para una cadena de restaurantes multisucursal, construida con arquitectura modular, principios **SOLID**, patrones de diseño GoF y persistencia directa sobre **PostgreSQL en la nube (Supabase)**.

---

## 🚀 Estado Actual del Proyecto

- **Base de Datos en la Nube:** Activa 24/7 en **Supabase (PostgreSQL)** con las 11 tablas normalizadas (1FN–3FN) y datos semilla de prueba.
- **Conexión JDBC:** Probada y funcionando vía SSL con la clase `ConexionDB` (Patrón *Singleton*).
- **Mapeo de Entidades:** Estructura base de las 11 entidades en el paquete `com.cadena.domain`.
- **Estructura Modular:** Paquetes base organizados para implementar en paralelo patrones de diseño y vistas.

> ⚠️ **Nota para el equipo:** Las clases de entidad cuentan con sus campos y relaciones principales mapeados a la BD, pero están en versión inicial (incompletas) para que cada integrante incorpore las validaciones de negocio y los patrones de diseño asignados.

---

## 📁 Arquitectura de Paquetes (`com.cadena.*`)

```text
src/main/java/com/cadena/
├── domain/                      # Entidades del negocio (11 tablas)
│   ├── enums/                   # Enumeraciones (EstadoPedido, RolUsuario, MetodoPago, etc.)
│   └── repository/              # Interfaces de acceso a datos (Principio DIP)
├── canales/                     # Estrategias y fábricas de canales (Strategy, Factory)
├── events/                      # Bus de eventos desacoplado (Observer / EventBus)
├── application/                 # Casos de uso y servicios del sistema
├── infrastructure/              # Implementación JDBC, adaptadores y base de datos
│   └── database/ConexionDB.java # Conexión centralizada a Supabase
└── ui/                          # Pantallas y vistas (Swing)
```

---

## 🗄️ Esquema de Base de Datos (11 Tablas Normalizadas)

1. `sucursal`: Sedes físicas del restaurante.
2. `usuario`: Roles (Mozo, Cajero, Cocinero, Almacenero, Repartidor, Gerente, Admin).
3. `canal_venta`: Salón, Para Llevar, Delivery Propio, Apps Externas, Invitado QR.
4. `producto`: Platos, combos, bebidas, promociones y adicionales.
5. `inventario`: Control de stock por producto y sucursal.
6. `pedido`: Cabecera del pedido (código de seguimiento, estado, totales).
7. `detalle_pedido`: Ítems del pedido (1FN), extras, modificaciones y notas a cocina.
8. `pago`: Relación 1:1 con pedido para prevenir cobros duplicados.
9. `reparto`: Relación 1:1 con pedido para seguimiento de delivery.
10. `historial_estado`: Trazabilidad y auditoría cronológica de cambios por área.
11. `encuesta_reclamo`: Registro de satisfacción y reclamos post-venta.

Los scripts SQL completos se encuentran en `src/main/resources/sql/`:
- `schema-postgresql.sql` (Ejecutado actualmente en Supabase)
- `schema-mysql.sql` (Alternativa para pruebas locales en MySQL)

---

## 🛠️ Cómo Clonar y Probar la Conexión

### 1. Clonar el repositorio
```bash
git clone https://github.com/lincoln-vega/SistemaRestaurante-Dise-oDePatrones.git
cd SistemaRestaurante-Dise-oDePatrones
```

### 2. Configuración de Base de Datos
El archivo de configuración ya viene listo en `src/main/resources/db.properties` apuntando a la base de datos de **Supabase**:
```properties
db.type=postgresql
db.host=db.jnbsghlfyqfpwmlggvsx.supabase.co
db.port=5432
db.name=postgres
db.user=postgres
db.password=diseñodepatrones
db.ssl=true
```

### 3. Probar la conexión desde terminal

Puedes compilar y ejecutar la clase principal `com.cadena.Main` para validar que tu máquina conecta sin problemas a la base de datos:

**Usando javac/java directamente:**
```bash
# Compilar clases
javac -cp "lib/postgresql-42.7.2.jar" -d bin $(find src/main/java -name "*.java")

# Copiar configuraciones
cp -r src/main/resources/* bin/

# Ejecutar Main
java -cp "bin:lib/postgresql-42.7.2.jar" com.cadena.Main
```

**Si usas Maven:**
```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="com.cadena.Main"
```

Si todo está correcto, verás en consola:
```text
==================================================
   SISTEMA DE GESTION DE PEDIDOS - RESTAURANTE   
==================================================
Probando conexion a Base de Datos...
-> [OK] Conexion exitosa a la Base de Datos.
```

---

## 👥 Próximas Tareas para el Equipo

1. **Vistas UI (Swing):** Conectar las 14 pantallas planificadas con las entidades de `com.cadena.domain`.
2. **Repositorios JDBC:** Implementar consultas SQL en `com.cadena.infrastructure.jdbc` implementando las interfaces de `com.cadena.domain.repository`.
3. **Patrones de Diseño a Integrar:**
   - **Composite / Decorator:** Para armado de combos e ingredientes adicionales en `ItemMenu` / `DetallePedido`.
   - **State:** Ciclo de vida del pedido (`Registrado` ➔ `Validado` ➔ `En Preparación` ➔ `Listo` ➔ `En Reparto` ➔ `Entregado`).
   - **Builder:** `PedidoBuilder` para simplificar la creación de pedidos complejos.
   - **Strategy / Factory Method:** Lógica de precios, delivery y descuentos por canal de venta.
   - **Observer:** Disparar notificaciones a través de `PedidoEventBus` hacia Cocina, Caja, Almacén y Reparto.
