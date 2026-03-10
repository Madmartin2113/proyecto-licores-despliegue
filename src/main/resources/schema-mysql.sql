CREATE TABLE IF NOT EXISTS presentaciones (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(120) NOT NULL,
    volumen_ml INT NOT NULL,
    tipo_envase VARCHAR(80) NOT NULL,
    precio_base DECIMAL(12,2) NOT NULL,
    CONSTRAINT chk_presentacion_volumen CHECK (volumen_ml > 0),
    CONSTRAINT chk_presentacion_precio CHECK (precio_base >= 0)
);

CREATE TABLE IF NOT EXISTS licores (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(120) NOT NULL,
    categoria VARCHAR(80) NOT NULL,
    grado_alcohol DECIMAL(5,2) NOT NULL,
    precio DECIMAL(12,2) NOT NULL,
    presentacion_id BIGINT NOT NULL,
    stock INT NOT NULL,
    CONSTRAINT fk_licor_presentacion FOREIGN KEY (presentacion_id) REFERENCES presentaciones(id),
    CONSTRAINT chk_licor_grado CHECK (grado_alcohol >= 0 AND grado_alcohol <= 100),
    CONSTRAINT chk_licor_precio CHECK (precio >= 0),
    CONSTRAINT chk_licor_stock CHECK (stock >= 0)
);
