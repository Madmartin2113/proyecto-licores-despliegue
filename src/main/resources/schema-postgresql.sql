CREATE TABLE IF NOT EXISTS presentaciones (
    id BIGSERIAL PRIMARY KEY,
    nombre VARCHAR(120) NOT NULL,
    volumen_ml INTEGER NOT NULL CHECK (volumen_ml > 0),
    tipo_envase VARCHAR(80) NOT NULL,
    precio_base NUMERIC(12,2) NOT NULL CHECK (precio_base >= 0)
);

CREATE TABLE IF NOT EXISTS licores (
    id BIGSERIAL PRIMARY KEY,
    nombre VARCHAR(120) NOT NULL,
    categoria VARCHAR(80) NOT NULL,
    grado_alcohol NUMERIC(5,2) NOT NULL CHECK (grado_alcohol >= 0 AND grado_alcohol <= 100),
    precio NUMERIC(12,2) NOT NULL CHECK (precio >= 0),
    presentacion_id BIGINT NOT NULL REFERENCES presentaciones(id),
    stock INTEGER NOT NULL CHECK (stock >= 0)
);
