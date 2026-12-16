-- Datos de EJEMPLO (ficticios) para desarrollo y demostraciones de STOA.
-- Se puede ejecutar las veces que quieras: borra los activos anteriores y
-- recalcula las fechas de las sesiones a partir de HOY, de modo que
-- siempre aparecen como próximas.
-- IntelliJ avisará de "Unsafe query: Delete without where": elige "Execute All"
-- (es una base de datos de desarrollo).

DELETE FROM activo;  -- las sesiones (recurso) se borran solas por ON DELETE CASCADE
DELETE FROM organizacion WHERE nombre LIKE '%(ejemplo)%';

-- Tres organizaciones ficticias, una por sector.
INSERT INTO organizacion (nombre, ciudad, web, sector_id) VALUES
  ('Biblioteca Municipal (ejemplo)', 'Toledo', 'https://example.org/biblioteca',
   (SELECT id FROM sector WHERE nombre = 'Bibliotecas')),
  ('Museo de la Ciudad (ejemplo)', 'Toledo', 'https://example.org/museo',
   (SELECT id FROM sector WHERE nombre = 'Museos')),
  ('Teatro Principal (ejemplo)', 'Toledo', 'https://example.org/teatro',
   (SELECT id FROM sector WHERE nombre = 'Artes escénicas y música'));

-- Doce activos. Orden de los valores booleanos tras el precio:
-- sin escalones, aseos adaptados, bucle magnético, lengua de signos,
-- subtitulado, sesión tranquila, lectura fácil.
INSERT INTO activo
  (titulo, descripcion, tipo_activo_id, organizacion_id, enlace_url,
   gratuito, precio_orientativo,
   acceso_sin_escalones, aseos_adaptados, bucle_magnetico, lengua_signos,
   subtitulado, sesion_tranquila, lectura_facil)
VALUES
  -- Biblioteca Municipal (ejemplo)
  ('Club de lectura de los jueves',
   'Lectura compartida de una novela al mes, con moderación y café. Abierto a cualquier persona.',
   (SELECT id FROM tipo_activo WHERE nombre = 'Taller o club de lectura'),
   (SELECT id FROM organizacion WHERE nombre = 'Biblioteca Municipal (ejemplo)'),
   'https://example.org/biblioteca/club-de-lectura',
   TRUE, 0, TRUE, TRUE, FALSE, FALSE, FALSE, FALSE, TRUE),
  ('Taller de escritura creativa',
   'Cuatro sesiones para empezar a escribir relatos cortos, con ejercicios y lectura en voz alta.',
   (SELECT id FROM tipo_activo WHERE nombre = 'Taller o club de lectura'),
   (SELECT id FROM organizacion WHERE nombre = 'Biblioteca Municipal (ejemplo)'),
   'https://example.org/biblioteca/taller-de-escritura',
   FALSE, 6.00, TRUE, TRUE, FALSE, FALSE, FALSE, TRUE, FALSE),
  ('Préstamo de libros en lectura fácil',
   'Colección de libros adaptados en lectura fácil, disponible para préstamo con el carné de la biblioteca.',
   (SELECT id FROM tipo_activo WHERE nombre = 'Préstamo de fondos'),
   (SELECT id FROM organizacion WHERE nombre = 'Biblioteca Municipal (ejemplo)'),
   'https://example.org/biblioteca/lectura-facil',
   TRUE, 0, TRUE, TRUE, FALSE, FALSE, FALSE, FALSE, TRUE),
  ('Préstamo de audiolibros y películas',
   'Audiolibros y películas subtituladas para llevarte a casa durante 15 días.',
   (SELECT id FROM tipo_activo WHERE nombre = 'Préstamo de fondos'),
   (SELECT id FROM organizacion WHERE nombre = 'Biblioteca Municipal (ejemplo)'),
   'https://example.org/biblioteca/audiolibros',
   TRUE, 0, TRUE, FALSE, FALSE, FALSE, TRUE, FALSE, FALSE),

  -- Museo de la Ciudad (ejemplo)
  ('Visita guiada a la colección permanente',
   'Recorrido de 60 minutos por las salas principales, con explicación de las piezas más destacadas.',
   (SELECT id FROM tipo_activo WHERE nombre = 'Visita guiada'),
   (SELECT id FROM organizacion WHERE nombre = 'Museo de la Ciudad (ejemplo)'),
   'https://example.org/museo/visita-guiada',
   FALSE, 5.00, TRUE, TRUE, TRUE, FALSE, FALSE, FALSE, FALSE),
  ('Visita guiada en lengua de signos',
   'La misma visita de la colección permanente, interpretada en lengua de signos española.',
   (SELECT id FROM tipo_activo WHERE nombre = 'Visita guiada'),
   (SELECT id FROM organizacion WHERE nombre = 'Museo de la Ciudad (ejemplo)'),
   'https://example.org/museo/visita-en-lengua-de-signos',
   TRUE, 0, TRUE, TRUE, FALSE, TRUE, FALSE, FALSE, FALSE),
  ('Visita en sesión tranquila',
   'Grupo reducido, luz suave y sin ruido añadido, pensada para personas sensibles a los estímulos.',
   (SELECT id FROM tipo_activo WHERE nombre = 'Visita guiada'),
   (SELECT id FROM organizacion WHERE nombre = 'Museo de la Ciudad (ejemplo)'),
   'https://example.org/museo/sesion-tranquila',
   TRUE, 0, TRUE, TRUE, FALSE, FALSE, FALSE, TRUE, TRUE),
  ('Exposición «Retratos de una ciudad»',
   'Fotografías y grabados que muestran cómo ha cambiado la ciudad en los últimos cien años.',
   (SELECT id FROM tipo_activo WHERE nombre = 'Exposición'),
   (SELECT id FROM organizacion WHERE nombre = 'Museo de la Ciudad (ejemplo)'),
   'https://example.org/museo/retratos-de-una-ciudad',
   FALSE, 3.00, TRUE, TRUE, FALSE, FALSE, FALSE, FALSE, TRUE),

  -- Teatro Principal (ejemplo)
  ('Ensayo abierto de la compañía residente',
   'Una tarde para ver cómo se ensaya un montaje antes del estreno y charlar con el elenco.',
   (SELECT id FROM tipo_activo WHERE nombre = 'Taller o ensayo abierto'),
   (SELECT id FROM organizacion WHERE nombre = 'Teatro Principal (ejemplo)'),
   'https://example.org/teatro/ensayo-abierto',
   TRUE, 0, TRUE, TRUE, FALSE, FALSE, FALSE, FALSE, FALSE),
  ('Taller de teatro para jóvenes',
   'Seis sesiones de expresión corporal e improvisación para personas de 14 a 20 años.',
   (SELECT id FROM tipo_activo WHERE nombre = 'Taller o ensayo abierto'),
   (SELECT id FROM organizacion WHERE nombre = 'Teatro Principal (ejemplo)'),
   'https://example.org/teatro/taller-jovenes',
   FALSE, 10.00, TRUE, TRUE, FALSE, FALSE, FALSE, FALSE, FALSE),
  ('Espectáculo «La casa del viento»',
   'Comedia dramática en dos actos, con sobretitulado en todas las funciones.',
   (SELECT id FROM tipo_activo WHERE nombre = 'Espectáculo'),
   (SELECT id FROM organizacion WHERE nombre = 'Teatro Principal (ejemplo)'),
   'https://example.org/teatro/la-casa-del-viento',
   FALSE, 12.00, TRUE, TRUE, TRUE, FALSE, TRUE, FALSE, FALSE),
  ('Concierto de cámara de invierno',
   'Cuarteto de cuerda con un programa de música del siglo XX. Sala con bucle magnético.',
   (SELECT id FROM tipo_activo WHERE nombre = 'Espectáculo'),
   (SELECT id FROM organizacion WHERE nombre = 'Teatro Principal (ejemplo)'),
   'https://example.org/teatro/concierto-de-invierno',
   FALSE, 8.00, TRUE, TRUE, TRUE, FALSE, FALSE, FALSE, FALSE);

-- Sesiones (recursos) de los activos con plazas. Fechas relativas a hoy.
-- Una sesión está completa (disponibles = 0) para poder probar ese caso.
INSERT INTO recurso (activo_id, fecha_inicio, fecha_fin, capacidad, disponibles) VALUES
  ((SELECT id FROM activo WHERE titulo = 'Club de lectura de los jueves'),
   TIMESTAMP(CURDATE() + INTERVAL 7 DAY, '18:00:00'), TIMESTAMP(CURDATE() + INTERVAL 7 DAY, '19:30:00'), 15, 9),
  ((SELECT id FROM activo WHERE titulo = 'Club de lectura de los jueves'),
   TIMESTAMP(CURDATE() + INTERVAL 14 DAY, '18:00:00'), TIMESTAMP(CURDATE() + INTERVAL 14 DAY, '19:30:00'), 15, 15),
  ((SELECT id FROM activo WHERE titulo = 'Club de lectura de los jueves'),
   TIMESTAMP(CURDATE() + INTERVAL 21 DAY, '18:00:00'), TIMESTAMP(CURDATE() + INTERVAL 21 DAY, '19:30:00'), 15, 4),

  ((SELECT id FROM activo WHERE titulo = 'Taller de escritura creativa'),
   TIMESTAMP(CURDATE() + INTERVAL 9 DAY, '17:30:00'), TIMESTAMP(CURDATE() + INTERVAL 9 DAY, '19:30:00'), 12, 5),
  ((SELECT id FROM activo WHERE titulo = 'Taller de escritura creativa'),
   TIMESTAMP(CURDATE() + INTERVAL 16 DAY, '17:30:00'), TIMESTAMP(CURDATE() + INTERVAL 16 DAY, '19:30:00'), 12, 12),

  ((SELECT id FROM activo WHERE titulo = 'Visita guiada a la colección permanente'),
   TIMESTAMP(CURDATE() + INTERVAL 5 DAY, '11:00:00'), TIMESTAMP(CURDATE() + INTERVAL 5 DAY, '12:00:00'), 20, 12),
  ((SELECT id FROM activo WHERE titulo = 'Visita guiada a la colección permanente'),
   TIMESTAMP(CURDATE() + INTERVAL 6 DAY, '11:00:00'), TIMESTAMP(CURDATE() + INTERVAL 6 DAY, '12:00:00'), 20, 20),
  ((SELECT id FROM activo WHERE titulo = 'Visita guiada a la colección permanente'),
   TIMESTAMP(CURDATE() + INTERVAL 12 DAY, '12:00:00'), TIMESTAMP(CURDATE() + INTERVAL 12 DAY, '13:00:00'), 20, 7),

  ((SELECT id FROM activo WHERE titulo = 'Visita guiada en lengua de signos'),
   TIMESTAMP(CURDATE() + INTERVAL 10 DAY, '12:00:00'), TIMESTAMP(CURDATE() + INTERVAL 10 DAY, '13:00:00'), 10, 0),
  ((SELECT id FROM activo WHERE titulo = 'Visita guiada en lengua de signos'),
   TIMESTAMP(CURDATE() + INTERVAL 24 DAY, '12:00:00'), TIMESTAMP(CURDATE() + INTERVAL 24 DAY, '13:00:00'), 10, 6),

  ((SELECT id FROM activo WHERE titulo = 'Visita en sesión tranquila'),
   TIMESTAMP(CURDATE() + INTERVAL 8 DAY, '10:00:00'), TIMESTAMP(CURDATE() + INTERVAL 8 DAY, '11:00:00'), 8, 8),
  ((SELECT id FROM activo WHERE titulo = 'Visita en sesión tranquila'),
   TIMESTAMP(CURDATE() + INTERVAL 22 DAY, '10:00:00'), TIMESTAMP(CURDATE() + INTERVAL 22 DAY, '11:00:00'), 8, 3),

  ((SELECT id FROM activo WHERE titulo = 'Ensayo abierto de la compañía residente'),
   TIMESTAMP(CURDATE() + INTERVAL 6 DAY, '19:00:00'), TIMESTAMP(CURDATE() + INTERVAL 6 DAY, '21:00:00'), 30, 18),

  ((SELECT id FROM activo WHERE titulo = 'Taller de teatro para jóvenes'),
   TIMESTAMP(CURDATE() + INTERVAL 11 DAY, '17:00:00'), TIMESTAMP(CURDATE() + INTERVAL 11 DAY, '19:00:00'), 16, 7),
  ((SELECT id FROM activo WHERE titulo = 'Taller de teatro para jóvenes'),
   TIMESTAMP(CURDATE() + INTERVAL 18 DAY, '17:00:00'), TIMESTAMP(CURDATE() + INTERVAL 18 DAY, '19:00:00'), 16, 16),
  ((SELECT id FROM activo WHERE titulo = 'Taller de teatro para jóvenes'),
   TIMESTAMP(CURDATE() + INTERVAL 25 DAY, '17:00:00'), TIMESTAMP(CURDATE() + INTERVAL 25 DAY, '19:00:00'), 16, 2);