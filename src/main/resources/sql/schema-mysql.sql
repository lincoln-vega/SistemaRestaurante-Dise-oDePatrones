-- ============================================================================
-- Sistema de Gestión de Pedidos - Cadena de Restaurantes
-- Paso 3: Script SQL DDL + Datos de Prueba (MySQL 8.0+)
-- Modelo Lógico Normalizado (1FN, 2FN, 3FN) - 11 Tablas
-- ============================================================================

CREATE DATABASE IF NOT EXISTS cadena_restaurantes
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE cadena_restaurantes;

SET FOREIGN_KEY_CHECKS = 0;
DROP TABLE IF EXISTS encuesta_reclamo;
DROP TABLE IF EXISTS historial_estado;
DROP TABLE IF EXISTS reparto;
DROP TABLE IF EXISTS pago;
DROP TABLE IF EXISTS detalle_pedido;
DROP TABLE IF EXISTS pedido;
DROP TABLE IF EXISTS inventario;
DROP TABLE IF EXISTS producto;
DROP TABLE IF EXISTS canal_venta;
DROP TABLE IF EXISTS usuario;
DROP TABLE IF EXISTS sucursal;
SET FOREIGN_KEY_CHECKS = 1;

-- 1. sucursal
CREATE TABLE sucursal (
    id_sucursal INT AUTO_INCREMENT PRIMARY KEY,
    nombre      VARCHAR(100) NOT NULL,
    ciudad      VARCHAR(80)  NOT NULL,
    direccion   VARCHAR(200) NOT NULL,
    activo      BOOLEAN      NOT NULL DEFAULT TRUE
) ENGINE=InnoDB;

-- 2. usuario
CREATE TABLE usuario (
    id_usuario    INT AUTO_INCREMENT PRIMARY KEY,
    id_sucursal   INT          NOT NULL,
    nombre        VARCHAR(120) NOT NULL,
    correo        VARCHAR(120) NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    rol           VARCHAR(30)  NOT NULL,
    activo        BOOLEAN      NOT NULL DEFAULT TRUE,
    CONSTRAINT uq_usuario_correo UNIQUE (correo),
    CONSTRAINT fk_usuario_sucursal FOREIGN KEY (id_sucursal) REFERENCES sucursal (id_sucursal),
    CONSTRAINT chk_usuario_rol CHECK (rol IN ('MOZO', 'CAJERO', 'COCINERO', 'ALMACENERO', 'REPARTIDOR', 'GERENTE', 'ADMIN'))
) ENGINE=InnoDB;

-- 3. canal_venta
CREATE TABLE canal_venta (
    id_canal         INT AUTO_INCREMENT PRIMARY KEY,
    nombre           VARCHAR(80)   NOT NULL,
    tipo_flujo       VARCHAR(40)   NOT NULL,
    requiere_reparto BOOLEAN       NOT NULL DEFAULT FALSE,
    descuento_base   DECIMAL(5,2)  NOT NULL DEFAULT 0.00,
    activo           BOOLEAN       NOT NULL DEFAULT TRUE,
    CONSTRAINT uq_canal_nombre UNIQUE (nombre),
    CONSTRAINT chk_canal_descuento CHECK (descuento_base >= 0 AND descuento_base <= 100)
) ENGINE=InnoDB;

-- 4. producto
CREATE TABLE producto (
    id_producto INT AUTO_INCREMENT PRIMARY KEY,
    nombre      VARCHAR(120)  NOT NULL,
    categoria   VARCHAR(60)   NOT NULL,
    tipo        VARCHAR(30)   NOT NULL,
    descripcion VARCHAR(300),
    precio_base DECIMAL(10,2) NOT NULL,
    activo      BOOLEAN       NOT NULL DEFAULT TRUE,
    CONSTRAINT chk_producto_tipo CHECK (tipo IN ('PLATO', 'COMBO', 'BEBIDA', 'PROMOCION', 'ADICIONAL')),
    CONSTRAINT chk_producto_precio CHECK (precio_base >= 0)
) ENGINE=InnoDB;

-- 5. inventario
CREATE TABLE inventario (
    id_inventario INT AUTO_INCREMENT PRIMARY KEY,
    id_sucursal   INT     NOT NULL,
    id_producto   INT     NOT NULL,
    stock_actual  INT     NOT NULL DEFAULT 0,
    stock_minimo  INT     NOT NULL DEFAULT 5,
    disponible    BOOLEAN NOT NULL DEFAULT TRUE,
    CONSTRAINT uq_inventario_sucursal_producto UNIQUE (id_sucursal, id_producto),
    CONSTRAINT fk_inventario_sucursal FOREIGN KEY (id_sucursal) REFERENCES sucursal (id_sucursal),
    CONSTRAINT fk_inventario_producto FOREIGN KEY (id_producto) REFERENCES producto (id_producto),
    CONSTRAINT chk_inventario_stock CHECK (stock_actual >= 0 AND stock_minimo >= 0)
) ENGINE=InnoDB;

-- 6. pedido
CREATE TABLE pedido (
    id_pedido          INT AUTO_INCREMENT PRIMARY KEY,
    codigo_seguimiento VARCHAR(20)   NOT NULL,
    id_sucursal        INT           NOT NULL,
    id_canal           INT           NOT NULL,
    id_usuario         INT           NULL,
    nombre_cliente     VARCHAR(120)  NOT NULL,
    telefono_cliente   VARCHAR(25)   NULL,
    numero_mesa        VARCHAR(15)   NULL,
    estado_actual      VARCHAR(30)   NOT NULL DEFAULT 'REGISTRADO',
    subtotal           DECIMAL(10,2) NOT NULL DEFAULT 0.00,
    descuento          DECIMAL(10,2) NOT NULL DEFAULT 0.00,
    total              DECIMAL(10,2) NOT NULL DEFAULT 0.00,
    fecha_creacion     TIMESTAMP     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT uq_pedido_codigo UNIQUE (codigo_seguimiento),
    CONSTRAINT fk_pedido_sucursal FOREIGN KEY (id_sucursal) REFERENCES sucursal (id_sucursal),
    CONSTRAINT fk_pedido_canal FOREIGN KEY (id_canal) REFERENCES canal_venta (id_canal),
    CONSTRAINT fk_pedido_usuario FOREIGN KEY (id_usuario) REFERENCES usuario (id_usuario),
    CONSTRAINT chk_pedido_estado CHECK (estado_actual IN ('REGISTRADO', 'VALIDADO', 'EN_PREPARACION', 'LISTO', 'EN_REPARTO', 'ENTREGADO', 'CANCELADO')),
    CONSTRAINT chk_pedido_montos CHECK (subtotal >= 0 AND descuento >= 0 AND total >= 0)
) ENGINE=InnoDB;

-- 7. detalle_pedido
CREATE TABLE detalle_pedido (
    id_detalle      INT AUTO_INCREMENT PRIMARY KEY,
    id_pedido       INT           NOT NULL,
    id_producto     INT           NOT NULL,
    cantidad        INT           NOT NULL,
    precio_unitario DECIMAL(10,2) NOT NULL,
    costo_extra     DECIMAL(10,2) NOT NULL DEFAULT 0.00,
    modificaciones  VARCHAR(255)  NULL,
    nota_cocina     VARCHAR(255)  NULL,
    CONSTRAINT fk_detalle_pedido FOREIGN KEY (id_pedido) REFERENCES pedido (id_pedido) ON DELETE CASCADE,
    CONSTRAINT fk_detalle_producto FOREIGN KEY (id_producto) REFERENCES producto (id_producto),
    CONSTRAINT chk_detalle_valores CHECK (cantidad > 0 AND precio_unitario >= 0 AND costo_extra >= 0)
) ENGINE=InnoDB;

-- 8. pago
CREATE TABLE pago (
    id_pago          INT AUTO_INCREMENT PRIMARY KEY,
    id_pedido        INT           NOT NULL,
    metodo_pago      VARCHAR(30)   NOT NULL,
    monto            DECIMAL(10,2) NOT NULL,
    estado_pago      VARCHAR(20)   NOT NULL DEFAULT 'PENDIENTE',
    referencia_unica VARCHAR(80)   NOT NULL,
    fecha_pago       TIMESTAMP     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT uq_pago_pedido UNIQUE (id_pedido),
    CONSTRAINT uq_pago_referencia UNIQUE (referencia_unica),
    CONSTRAINT fk_pago_pedido FOREIGN KEY (id_pedido) REFERENCES pedido (id_pedido),
    CONSTRAINT chk_pago_estado CHECK (estado_pago IN ('PENDIENTE', 'PAGADO', 'ANULADO')),
    CONSTRAINT chk_pago_monto CHECK (monto >= 0)
) ENGINE=InnoDB;

-- 9. reparto
CREATE TABLE reparto (
    id_reparto         INT AUTO_INCREMENT PRIMARY KEY,
    id_pedido          INT          NOT NULL,
    id_repartidor      INT          NULL,
    plataforma_externa VARCHAR(60)  NULL,
    direccion_entrega  VARCHAR(220) NOT NULL,
    estado_envio       VARCHAR(30)  NOT NULL DEFAULT 'PENDIENTE_ASIGNACION',
    fecha_entrega      TIMESTAMP    NULL,
    CONSTRAINT uq_reparto_pedido UNIQUE (id_pedido),
    CONSTRAINT fk_reparto_pedido FOREIGN KEY (id_pedido) REFERENCES pedido (id_pedido),
    CONSTRAINT fk_reparto_repartidor FOREIGN KEY (id_repartidor) REFERENCES usuario (id_usuario),
    CONSTRAINT chk_reparto_estado CHECK (estado_envio IN ('PENDIENTE_ASIGNACION', 'ASIGNADO', 'EN_CAMINO', 'ENTREGADO', 'INCIDENCIA'))
) ENGINE=InnoDB;

-- 10. historial_estado
CREATE TABLE historial_estado (
    id_historial INT AUTO_INCREMENT PRIMARY KEY,
    id_pedido    INT         NOT NULL,
    estado       VARCHAR(30) NOT NULL,
    area         VARCHAR(30) NOT NULL,
    id_usuario   INT         NULL,
    fecha_hora   TIMESTAMP   NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_historial_pedido FOREIGN KEY (id_pedido) REFERENCES pedido (id_pedido) ON DELETE CASCADE,
    CONSTRAINT fk_historial_usuario FOREIGN KEY (id_usuario) REFERENCES usuario (id_usuario)
) ENGINE=InnoDB;

-- 11. encuesta_reclamo
CREATE TABLE encuesta_reclamo (
    id_registro     INT AUTO_INCREMENT PRIMARY KEY,
    id_pedido       INT          NOT NULL,
    tipo            VARCHAR(20)  NOT NULL,
    calificacion    INT          NULL,
    comentario      VARCHAR(500) NULL,
    estado_atencion VARCHAR(20)  NOT NULL DEFAULT 'REGISTRADO',
    fecha_registro  TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_encuesta_pedido FOREIGN KEY (id_pedido) REFERENCES pedido (id_pedido),
    CONSTRAINT chk_encuesta_tipo CHECK (tipo IN ('SATISFACCION', 'RECLAMO')),
    CONSTRAINT chk_encuesta_calif CHECK (calificacion IS NULL OR (calificacion BETWEEN 1 AND 5)),
    CONSTRAINT chk_encuesta_estado CHECK (estado_atencion IN ('REGISTRADO', 'EN_REVISION', 'RESUELTO'))
) ENGINE=InnoDB;

CREATE INDEX idx_pedido_sucursal_estado ON pedido (id_sucursal, estado_actual);
CREATE INDEX idx_historial_pedido_fecha ON historial_estado (id_pedido, fecha_hora);

-- DATOS DE PRUEBA
INSERT INTO sucursal (nombre, ciudad, direccion) VALUES
('Sede Lima Norte', 'Lima', 'Av. Alfredo Mendiola 1400, Los Olivos'),
('Sede Miraflores', 'Lima', 'Av. Larco 850, Miraflores'),
('Sede Arequipa Centro', 'Arequipa', 'Calle Mercaderes 310, Arequipa');

INSERT INTO usuario (id_sucursal, nombre, correo, password_hash, rol) VALUES
(1, 'Carlos Mendoza', 'gerente@cadena.pe', 'hash_demo_123', 'GERENTE'),
(1, 'Lucia Torres', 'mozo1@cadena.pe', 'hash_demo_123', 'MOZO'),
(1, 'Jorge Paredes', 'caja1@cadena.pe', 'hash_demo_123', 'CAJERO'),
(1, 'Ana Quispe', 'cocina1@cadena.pe', 'hash_demo_123', 'COCINERO'),
(1, 'Luis Ramos', 'reparto1@cadena.pe', 'hash_demo_123', 'REPARTIDOR');

INSERT INTO canal_venta (nombre, tipo_flujo, requiere_reparto, descuento_base) VALUES
('Atención en Salón', 'SALON', FALSE, 0.00),
('Para Llevar', 'PARA_LLEVAR', FALSE, 5.00),
('Delivery Propio', 'DELIVERY_PROPIO', TRUE, 0.00),
('Plataforma Externa', 'APP_EXTERNA', TRUE, 0.00),
('Autopedido QR Invitado', 'INVITADO_QR', FALSE, 0.00);

INSERT INTO producto (nombre, categoria, tipo, descripcion, precio_base) VALUES
('Lomo Saltado Clásico', 'Fondos', 'PLATO', 'Carne flameada al wok con papas fritas y arroz', 32.00),
('Combo Familiar Criollo', 'Combos', 'COMBO', '2 Lomos Saltados + 1 Arroz con Pollo + Jarra de Chicha 1L', 89.00),
('Chicha Morada 500ml', 'Bebidas', 'BEBIDA', 'Chicha morada artesanal fría', 8.00),
('Pollo a la Brasa 1/4', 'Brasas', 'PLATO', '1/4 de pollo con papas fritas y ensalada', 24.00);

INSERT INTO inventario (id_sucursal, id_producto, stock_actual, stock_minimo, disponible) VALUES
(1, 1, 25, 5, TRUE),
(1, 2, 10, 3, TRUE),
(1, 3, 40, 10, TRUE),
(1, 4, 0, 5, FALSE);

INSERT INTO pedido (codigo_seguimiento, id_sucursal, id_canal, id_usuario, nombre_cliente, numero_mesa, estado_actual, subtotal, descuento, total) VALUES
('PED-1001', 1, 1, 2, 'Mesa 04', 'M-04', 'EN_PREPARACION', 43.00, 0.00, 43.00);

INSERT INTO detalle_pedido (id_pedido, id_producto, cantidad, precio_unitario, costo_extra, modificaciones, nota_cocina) VALUES
(1, 1, 1, 32.00, 3.00, 'Extra huevo frito, sin tomate', 'Término tres cuartos'),
(1, 3, 1, 8.00, 0.00, 'Sin hielo', NULL);

INSERT INTO historial_estado (id_pedido, estado, area, id_usuario) VALUES
(1, 'REGISTRADO', 'POS', 2),
(1, 'VALIDADO', 'ALMACEN', NULL),
(1, 'EN_PREPARACION', 'COCINA', 4);

INSERT INTO pedido (codigo_seguimiento, id_sucursal, id_canal, id_usuario, nombre_cliente, telefono_cliente, estado_actual, subtotal, descuento, total) VALUES
('PED-1002', 1, 3, NULL, 'Andrea Salazar', '987654321', 'ENTREGADO', 89.00, 0.00, 89.00);

INSERT INTO detalle_pedido (id_pedido, id_producto, cantidad, precio_unitario, costo_extra, modificaciones, nota_cocina) VALUES
(2, 2, 1, 89.00, 0.00, 'Ají aparte', 'Empacar bien sellado');

INSERT INTO pago (id_pedido, metodo_pago, monto, estado_pago, referencia_unica) VALUES
(2, 'YAPE_PLIN', 89.00, 'PAGADO', 'YAPE-20261119-0002');

INSERT INTO reparto (id_pedido, id_repartidor, direccion_entrega, estado_envio, fecha_entrega) VALUES
(2, 5, 'Jr. Las Palmeras 420, Los Olivos', 'ENTREGADO', CURRENT_TIMESTAMP);

INSERT INTO historial_estado (id_pedido, estado, area, id_usuario) VALUES
(2, 'REGISTRADO', 'SISTEMA', NULL),
(2, 'VALIDADO', 'CAJA', 3),
(2, 'EN_PREPARACION', 'COCINA', 4),
(2, 'EN_REPARTO', 'REPARTO', 5),
(2, 'ENTREGADO', 'REPARTO', 5);

INSERT INTO encuesta_reclamo (id_pedido, tipo, calificacion, comentario, estado_atencion) VALUES
(2, 'SATISFACCION', 5, 'Llegó caliente y a tiempo.', 'RESUELTO');
