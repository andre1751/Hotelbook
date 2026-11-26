-- Tabla de clientes
CREATE TABLE IF NOT EXISTS clientes (
    id SERIAL PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    email VARCHAR(100),
    telefono VARCHAR(20),
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Tabla de recursos (salas, equipos, etc.)
CREATE TABLE IF NOT EXISTS recursos (
    id SERIAL PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    descripcion TEXT,
    tipo VARCHAR(50), -- SALA, EQUIPO, OTRO
    capacidad INTEGER,
    disponible BOOLEAN DEFAULT TRUE,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Tabla de reservas
CREATE TABLE IF NOT EXISTS reservas (
    id SERIAL PRIMARY KEY,
    fecha_inicio DATE NOT NULL,
    fecha_fin DATE NOT NULL,
    cliente_id INTEGER NOT NULL REFERENCES clientes(id) ON DELETE CASCADE,
    recurso_id INTEGER NOT NULL REFERENCES recursos(id) ON DELETE CASCADE,
    estado VARCHAR(50) DEFAULT 'PENDIENTE', -- PENDIENTE, CONFIRMADA, CANCELADA
    descripcion TEXT,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    fecha_actualizacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Índices para optimizar búsquedas
CREATE INDEX IF NOT EXISTS idx_reservas_cliente ON reservas(cliente_id);
CREATE INDEX IF NOT EXISTS idx_reservas_recurso ON reservas(recurso_id);
CREATE INDEX IF NOT EXISTS idx_reservas_fechas ON reservas(fecha_inicio, fecha_fin);
CREATE INDEX IF NOT EXISTS idx_reservas_estado ON reservas(estado);

-- Datos de ejemplo
INSERT INTO clientes (nombre, email, telefono) VALUES
('Juan García', 'juan@example.com', '555-0001'),
('María López', 'maria@example.com', '555-0002'),
('Carlos Rodríguez', 'carlos@example.com', '555-0003');

INSERT INTO recursos (nombre, descripcion, tipo, capacidad) VALUES
('Sala de Reuniones A', 'Sala con capacidad para 10 personas', 'SALA', 10),
('Sala de Reuniones B', 'Sala con capacidad para 20 personas', 'SALA', 20),
('Proyector', 'Proyector Sony para presentaciones', 'EQUIPO', 1),
('Sala Auditorio', 'Auditorio con 50 asientos', 'SALA', 50);
