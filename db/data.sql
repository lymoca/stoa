-- Solo para desarrollo: limpia los datos antes de volver a cargarlos
SET FOREIGN_KEY_CHECKS = 0;
DELETE FROM recurso;
DELETE FROM activo;
DELETE FROM tipo_activo;
DELETE FROM usuario;
DELETE FROM organizacion;
DELETE FROM sector;
SET FOREIGN_KEY_CHECKS = 1;

-- Los 13 sectores
INSERT INTO sector (nombre) VALUES
  ('Bibliotecas'),
  ('Museos'),
  ('Galerías y subastas'),
  ('Artes escénicas y música'),
  ('Editorial'),
  ('Cine'),
  ('Arteterapia'),
  ('Turismo'),
  ('Videojuegos'),
  ('Diseño'),
  ('Administración pública'),
  ('Asociaciones y fundaciones'),
  ('Medios, audio y publicidad');

-- 3 organizaciones reales de Toledo (de 3 sectores)
INSERT INTO organizacion (nombre, ciudad, sector_id) VALUES
  ('Biblioteca de Castilla-La Mancha', 'Toledo', (SELECT id FROM sector WHERE nombre = 'Bibliotecas')),
  ('Museo de Santa Cruz', 'Toledo', (SELECT id FROM sector WHERE nombre = 'Museos')),
  ('Teatro de Rojas', 'Toledo', (SELECT id FROM sector WHERE nombre = 'Artes escénicas y música'));

-- Tipos de activo: definen la familia (plaza, préstamo o enlace)
INSERT INTO tipo_activo (nombre, familia, sector_id) VALUES
  ('Préstamo de fondos', 'PRESTAMO', (SELECT id FROM sector WHERE nombre = 'Bibliotecas')),
  ('Taller o club de lectura', 'PLAZA', (SELECT id FROM sector WHERE nombre = 'Bibliotecas')),
  ('Visita guiada', 'PLAZA', (SELECT id FROM sector WHERE nombre = 'Museos')),
  ('Exposición', 'ENLACE', (SELECT id FROM sector WHERE nombre = 'Museos')),
  ('Espectáculo', 'ENLACE', (SELECT id FROM sector WHERE nombre = 'Artes escénicas y música')),
  ('Taller o ensayo abierto', 'PLAZA', (SELECT id FROM sector WHERE nombre = 'Artes escénicas y música'));