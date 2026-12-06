SET FOREIGN_KEY_CHECKS = 0;
DROP TABLE IF EXISTS recurso, activo, tipo_activo, usuario, organizacion, sector;
SET FOREIGN_KEY_CHECKS = 1;

CREATE TABLE sector (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  nombre VARCHAR(80) NOT NULL UNIQUE
);

CREATE TABLE organizacion (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  nombre VARCHAR(150) NOT NULL,
  ciudad VARCHAR(80),
  web VARCHAR(255),
  sector_id BIGINT NOT NULL,
  FOREIGN KEY (sector_id) REFERENCES sector(id)
);

CREATE TABLE usuario (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  alias VARCHAR(50) NOT NULL UNIQUE,
  email VARCHAR(150) NOT NULL UNIQUE,
  password_hash VARCHAR(100) NOT NULL,
  rol ENUM('CIUDADANIA','GESTOR','ADMIN') NOT NULL DEFAULT 'CIUDADANIA',
  organizacion_id BIGINT NULL,
  consentimiento_rgpd BOOLEAN NOT NULL DEFAULT FALSE,
  creado_en TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (organizacion_id) REFERENCES organizacion(id)
);

CREATE TABLE tipo_activo (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  nombre VARCHAR(100) NOT NULL,
  familia ENUM('PLAZA','PRESTAMO','ENLACE') NOT NULL,
  sector_id BIGINT NOT NULL,
  FOREIGN KEY (sector_id) REFERENCES sector(id)
);

CREATE TABLE activo (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  titulo VARCHAR(200) NOT NULL,
  descripcion TEXT,
  tipo_activo_id BIGINT NOT NULL,
  organizacion_id BIGINT NOT NULL,
  imagen_url VARCHAR(500),
  imagen_credito VARCHAR(200),
  enlace_url VARCHAR(500),
  precio_orientativo DECIMAL(8,2) NOT NULL DEFAULT 0,
  gratuito BOOLEAN NOT NULL DEFAULT TRUE,
  acceso_sin_escalones BOOLEAN NOT NULL DEFAULT FALSE,
  aseos_adaptados BOOLEAN NOT NULL DEFAULT FALSE,
  bucle_magnetico BOOLEAN NOT NULL DEFAULT FALSE,
  lengua_signos BOOLEAN NOT NULL DEFAULT FALSE,
  subtitulado BOOLEAN NOT NULL DEFAULT FALSE,
  sesion_tranquila BOOLEAN NOT NULL DEFAULT FALSE,
  lectura_facil BOOLEAN NOT NULL DEFAULT FALSE,
  FOREIGN KEY (tipo_activo_id) REFERENCES tipo_activo(id),
  FOREIGN KEY (organizacion_id) REFERENCES organizacion(id)
);

CREATE TABLE recurso (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  activo_id BIGINT NOT NULL,
  fecha_inicio DATETIME NOT NULL,
  fecha_fin DATETIME NOT NULL,
  capacidad INT NOT NULL,
  disponibles INT NOT NULL,
  CONSTRAINT chk_capacidad CHECK (capacidad > 0),
  CONSTRAINT chk_disponibles CHECK (disponibles >= 0 AND disponibles <= capacidad),
  CONSTRAINT chk_fechas CHECK (fecha_fin >= fecha_inicio),
  FOREIGN KEY (activo_id) REFERENCES activo(id) ON DELETE CASCADE
);