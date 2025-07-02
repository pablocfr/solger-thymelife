-- DROP TABLES en orden de dependencia (hijos antes que padres)
DROP TABLE IF EXISTS pago;
DROP TABLE IF EXISTS programar_servicio;
DROP TABLE IF EXISTS notificacion;
DROP TABLE IF EXISTS detalle_servicio;
DROP TABLE IF EXISTS orden_servicio;
DROP TABLE IF EXISTS cliente;
DROP TABLE IF EXISTS usuario;
DROP TABLE IF EXISTS tipo_servicio;
DROP TABLE IF EXISTS distrito;
DROP TABLE IF EXISTS inventario; -- No tiene FKs de otras tablas, puede ir en cualquier orden después de las que dependen de ella
DROP TABLE IF EXISTS reporte;    -- No tiene FKs de otras tablas, puede ir en cualquier orden después de las que dependen de ella

-- 1. distrito
CREATE TABLE distrito (
                          id_distrito INT PRIMARY KEY AUTO_INCREMENT,
                          nombre_distrito VARCHAR(100) NOT NULL
);

-- Data for distrito
INSERT INTO distrito (nombre_distrito) VALUES
                                           ('Miraflores'),
                                           ('San Isidro'),
                                           ('Surco'),
                                           ('Barranco'),
                                           ('La Molina'),
                                           ('Chorrillos'),
                                           ('Pueblo Libre'),
                                           ('Magdalena del Mar'),
                                           ('Lince'),
                                           ('Jesús María');

-- 2. cliente
CREATE TABLE cliente (
                         id_cliente INT PRIMARY KEY AUTO_INCREMENT,
                         id_distrito INT,
                         nombre_apellido VARCHAR(150),
                         razon_social VARCHAR(150),
                         ruc VARCHAR(12),
                         direccion VARCHAR(200),
                         telefono VARCHAR(50),
                         correo VARCHAR(100),
                         giro_negocio VARCHAR(100),
                         estado TINYINT(1) DEFAULT 1, -- Borrado lógico
                         FOREIGN KEY (id_distrito) REFERENCES distrito(id_distrito)

);

INSERT INTO cliente (id_distrito, nombre_apellido, razon_social, ruc, direccion, telefono, correo, giro_negocio) VALUES
                                                                                                                     (1, 'Juan Pérez García', 'Soluciones Integrales SAC', '20123456789', 'Av. Pardo 123', '987654321', 'juan.perez@example.com', 'Consultoría TI'),
                                                                                                                     (2, 'Diego Armando', 'Tecno Global EIRL', '20987654321', 'Calle Las Begonias 456', '912345678', 'contacto@tecno.com', 'Desarrollo de Software'),
                                                                                                                     (3, 'María López Fernández', NULL, NULL, 'Jr. Los Claveles 789', '955443322', 'maria.lopez@example.com', 'Diseño Gráfico'),
                                                                                                                     (4, 'Rafael Caro Quintero', 'Innovatech SAC', '20112233445', 'Av. Grau 101', '933221100', 'info@innovatech.com', 'Marketing Digital'),
                                                                                                                     (5, 'Carlos Sánchez Ruiz', NULL, NULL, 'Urb. La Planicie 500', '977889900', 'carlos.sanchez@example.com', 'Contabilidad'),
                                                                                                                     (6, 'Noel Rosas Camilo', 'Global Services SAC', '20567890123', 'Av. Comandante Espinar 321', '901234567', 'gerencia@globalservices.com', 'Logística'),
                                                                                                                     (7, 'Ana Gómez Castro', NULL, NULL, 'Av. Del Parque Norte 876', '944556677', 'ana.gomez@example.com', 'Educación'),
                                                                                                                     (8, 'Sara Milagros Reyes', 'Data Solutions S.A.', '20098765432', 'Jr. Las Moras 234', '966778899', 'ventas@datasolutions.com', 'Análisis de Datos'),
                                                                                                                     (9, 'Pedro Ramírez Soto', NULL, NULL, 'Jr. 28 de Julio 654', '922334455', 'pedro.ramirez@example.com', 'Eventos'),
                                                                                                                     (10, 'Miguel Yanamango Salazar', 'Cyber Security Perú SAC', '20135792468', 'Calle El Polo 987', '998877665', 'admin@cybersecurity.com', 'Ciberseguridad'),
                                                                                                                     (3, 'Laura Espinoza Ruiz', NULL, NULL, 'Av. Caminos del Inca 456', '914223344', 'laura.espinoza@example.com', 'Publicidad'),
                                                                                                                     (1, 'Julio Meza Peña', 'CleanTech EIRL', '20881234912', 'Calle Los Sauces 234', '987112233', 'info@cleantech.com', 'Energías Renovables');


-- 3. tipo_servicio
CREATE TABLE tipo_servicio (
                               id_tipo_servicio INT PRIMARY KEY AUTO_INCREMENT,
                               nombre_servicio VARCHAR(100) NOT NULL
);

INSERT INTO tipo_servicio (nombre_servicio) VALUES
                                                ('Mantenimiento de Redes'),
                                                ('Desarrollo Web'),
                                                ('Soporte Técnico'),
                                                ('Consultoría SEO'),
                                                ('Auditoría Financiera'),
                                                ('Instalación de Software'),
                                                ('Capacitación en TI'),
                                                ('Diseño de Bases de Datos'),
                                                ('Implementación ERP'),
                                                ('Ciberseguridad Preventiva');

-- 4. orden_servicio (una orden general contratada por un cliente)
CREATE TABLE orden_servicio (
                                id_orden_servicio INT PRIMARY KEY AUTO_INCREMENT,
                                id_cliente INT,
                                direccion_servicio VARCHAR(200),
                                adelanto DECIMAL(10,2),
                                total_cobrado DECIMAL(10,2),
                                informacion_adicional TEXT,
                                fecha_contratacion DATE,
                                FOREIGN KEY (id_cliente) REFERENCES cliente(id_cliente)
);

-- Data for orden_servicio
INSERT INTO orden_servicio (id_cliente, direccion_servicio, adelanto, total_cobrado, informacion_adicional, fecha_contratacion) VALUES
                                                                                                                                    (1, 'Av. Pardo 123, Miraflores', 150.00, 500.00, 'Necesitan revisión de servidores', '2025-06-01'),
                                                                                                                                    (2, 'Calle Las Begonias 456, San Isidro', 300.00, 1200.00, 'Desarrollo de landing page', '2025-06-05'),
                                                                                                                                    (3, 'Jr. Los Claveles 789, Surco', 50.00, 200.00, 'Diseño de logo para nueva marca', '2025-06-10'),
                                                                                                                                    (4, 'Av. Grau 101, Barranco', 200.00, 800.00, 'Campaña de Google Ads', '2025-06-12'),
                                                                                                                                    (5, 'Urb. La Planicie 500, La Molina', 100.00, 400.00, 'Preparación de estados financieros', '2025-06-15'),
                                                                                                                                    (6, 'Av. Comandante Espinar 321, Miraflores', 250.00, 1000.00, 'Optimización de cadena de suministro', '2025-06-18'),
                                                                                                                                    (7, 'Av. Del Parque Norte 876, San Isidro', 120.00, 600.00, 'Capacitación en uso de software contable', '2025-06-20'),
                                                                                                                                    (8, 'Jr. Las Moras 234, Surco', 180.00, 750.00, 'Migración de base de datos a la nube', '2025-06-22'),
                                                                                                                                    (9, 'Jr. 28 de Julio 654, Barranco', 70.00, 300.00, 'Soporte para evento corporativo', '2025-06-25'),
                                                                                                                                    (10, 'Calle El Polo 987, La Molina', 400.00, 1500.00, 'Análisis de vulnerabilidades', '2025-06-28');


-- 5. detalle_servicio (servicios específicos dentro de la orden)
CREATE TABLE detalle_servicio (
                                  id_detalle_servicio INT PRIMARY KEY AUTO_INCREMENT,
                                  id_orden_servicio INT,
                                  id_tipo_servicio INT,
                                  estado_servicio VARCHAR(50),
                                  pago DECIMAL(10,2), -- This is the amount paid/value for this specific service detail
                                  fecha_realizacion DATE,
                                  fecha_inicio_documento DATE,
                                  fecha_vencimiento DATE,
                                  descripcion TEXT,
                                  informacion_adicional TEXT,
                                  FOREIGN KEY (id_orden_servicio) REFERENCES orden_servicio(id_orden_servicio),
                                  FOREIGN KEY (id_tipo_servicio) REFERENCES tipo_servicio(id_tipo_servicio)
);

-- Data for detalle_servicio
INSERT INTO detalle_servicio (id_orden_servicio, id_tipo_servicio, estado_servicio, pago, fecha_realizacion, fecha_inicio_documento, fecha_vencimiento, descripcion, informacion_adicional) VALUES
                                                                                                                                                                                                (1, 1, 'Completado', 500.00, '2025-06-03', '2025-06-01', '2025-06-08', 'Revisión y configuración de routers.', 'Se actualizó firmware.'),
                                                                                                                                                                                                (2, 2, 'En Progreso', 600.00, NULL, '2025-06-06', '2025-07-05', 'Diseño y desarrollo de sitio web informativo.', 'Requiere aprobación de contenido.'),
                                                                                                                                                                                                (3, 3, 'Pendiente', 200.00, NULL, '2025-06-11', '2025-06-18', 'Soporte para instalación de impresora.', 'Cliente contactará para coordinar.'),
                                                                                                                                                                                                (4, 4, 'Completado', 800.00, '2025-06-15', '2025-06-13', '2025-07-13', 'Análisis de palabras clave y optimización on-page.', 'Informe de resultados enviado.'),
                                                                                                                                                                                                (5, 5, 'En Progreso', 200.00, NULL, '2025-06-16', '2025-07-16', 'Auditoría de libros contables para el 2024.', 'Pendiente revisión de documentos.'),
                                                                                                                                                                                                (6, 6, 'Pendiente', 500.00, NULL, '2025-06-19', '2025-06-26', 'Instalación de software de gestión de inventario.', 'Esperando licencia del cliente.'),
                                                                                                                                                                                                (7, 7, 'Completado', 600.00, '2025-06-21', '2025-06-20', '2025-06-27', 'Taller de capacitación en Excel avanzado.', 'Evaluaciones con buenos resultados.'),
                                                                                                                                                                                                (8, 8, 'En Progreso', 300.00, NULL, '2025-06-23', '2025-07-23', 'Diseño de esquema de base de datos para CRM.', 'Primera fase de diseño completada.'),
                                                                                                                                                                                                (9, 9, 'Pendiente', 300.00, NULL, '2025-06-26', '2025-07-02', 'Configuración de red para evento con 50 usuarios.', 'Pendiente confirmación de fecha exacta.'),
                                                                                                                                                                                                (10, 10, 'En Progreso', 750.00, NULL, '2025-06-29', '2025-07-29', 'Pruebas de penetración externas.', 'Resultados preliminares en análisis.');

-- 6. usuario (trabajador del sistema)
CREATE TABLE usuario (
                         id_trabajador INT PRIMARY KEY AUTO_INCREMENT,
                         nombre VARCHAR(150),
                         rol VARCHAR(50),
                         correo VARCHAR(100),
                         activo BOOLEAN
);

-- Data for usuario
INSERT INTO usuario (nombre, rol, correo, activo) VALUES
                                                      ('Luis Torres', 'Técnico', 'luis.torres@solger.com', TRUE),
                                                      ('Ana Ramirez', 'Desarrollador', 'ana.ramirez@solger.com', TRUE),
                                                      ('Pedro Gomez', 'Diseñador', 'pedro.gomez@solger.com', TRUE),
                                                      ('Sofia Vargas', 'Contador', 'sofia.vargas@solger.com', TRUE),
                                                      ('Javier Soto', 'Consultor', 'javier.soto@solger.com', TRUE),
                                                      ('Elena Diaz', 'Gerente', 'elena.diaz@solger.com', TRUE),
                                                      ('Ricardo Castro', 'Marketing', 'ricardo.castro@solger.com', TRUE),
                                                      ('Mariana Nuñez', 'Analista BD', 'mariana.nunez@solger.com', TRUE),
                                                      ('Fernando Landa', 'Soporte Eventos', 'fernando.landa@solger.com', TRUE),
                                                      ('Gabriela Salas', 'Seguridad TI', 'gabriela.salas@solger.com', TRUE);

-- 7. programar_servicio (programación de un detalle con trabajador asignado)
CREATE TABLE programar_servicio (
                                    id_programacion INT PRIMARY KEY AUTO_INCREMENT,
                                    id_detalle_servicio INT,
                                    id_trabajador INT,
                                    fecha_programacion DATE,
                                    estado_servicio VARCHAR(50),
                                    observaciones TEXT,
                                    FOREIGN KEY (id_detalle_servicio) REFERENCES detalle_servicio(id_detalle_servicio),
                                    FOREIGN KEY (id_trabajador) REFERENCES usuario(id_trabajador)
);

INSERT INTO programar_servicio (id_detalle_servicio, id_trabajador, estado_servicio, observaciones) VALUES
                                                                                                        (1, 1, 'Asignado', 'Revisión y mantenimiento de red, coordinado con cliente.'),
                                                                                                        (2, 2, 'En Ejecución', 'Desarrollo de frontend iniciado.'),
                                                                                                        (3, 1, 'Pendiente', 'Esperando confirmación de hora con cliente.'),
                                                                                                        (4, 7, 'Completado', 'Campaña finalizada con buenos resultados.'),
                                                                                                        (5, 4, 'En Ejecución', 'Revisando documentación contable.'),
                                                                                                        (6, 1, 'Asignado', 'Pendiente instalación en sitio del cliente.'),
                                                                                                        (7, 5, 'Completado', 'Taller realizado con éxito.'),
                                                                                                        (8, 8, 'En Ejecución', 'Diseño lógico de la base de datos completado.'),
                                                                                                        (9, 1, 'Pendiente', 'Coordinando detalles técnicos para el evento.'),
                                                                                                        (10, 10, 'En Ejecución', 'Realizando escaneo de vulnerabilidades.');


-- 8. notificacion
CREATE TABLE notificacion (
                              id_notificacion INT PRIMARY KEY AUTO_INCREMENT,
                              id_detalle_servicio INT, -- Corrected FK to reference detalle_servicio
                              tipo_notificacion VARCHAR(50),
                              fecha_notificacion DATE,
                              estado_notificacion VARCHAR(50),
                              mensaje TEXT,
                              FOREIGN KEY (id_detalle_servicio) REFERENCES detalle_servicio(id_detalle_servicio)
);

INSERT INTO notificacion (id_detalle_servicio, tipo_notificacion, fecha_notificacion, estado_notificacion, mensaje) VALUES
                                                                                                                        (1, 'Recordatorio', '2025-06-02', 'Enviado', 'Recordatorio de mantenimiento de red para Soluciones Integrales SAC.'),
                                                                                                                        (2, 'Actualización', '2025-06-07', 'Enviado', 'Avance del 30% en el desarrollo web para Tecno Global EIRL.'),
                                                                                                                        (3, 'Alerta', '2025-06-12', 'Pendiente', 'Servicio de soporte pendiente de coordinación con Maria Lopez Fernandez.'),
                                                                                                                        (4, 'Completado', '2025-06-16', 'Enviado', 'Servicio de consultoría SEO completado para Innovatech SAC.'),
                                                                                                                        (5, 'Recordatorio', '2025-06-17', 'Enviado', 'Recordatorio de entrega de documentos para auditoría de Carlos Sanchez Ruiz.'),
                                                                                                                        (6, 'Actualización', '2025-06-20', 'Enviado', 'Preparación para instalación de software en Global Services SAC.'),
                                                                                                                        (7, 'Completado', '2025-06-22', 'Enviado', 'Capacitación en TI finalizada para Ana Gomez Castro.'),
                                                                                                                        (8, 'Recordatorio', '2025-06-24', 'Enviado', 'Próxima reunión para diseño de DB con Data Solutions S.A.'),
                                                                                                                        (9, 'Alerta', '2025-06-27', 'Pendiente', 'Servicio de programación de eventos pendiente de confirmación con Pedro Ramirez Soto.'),
                                                                                                                        (10, 'Actualización', '2025-06-29', 'Enviado', 'Análisis de vulnerabilidades en curso para Cyber Security Peru SAC.');

-- 9. inventario
CREATE TABLE inventario (
                            id_item INT PRIMARY KEY AUTO_INCREMENT,
                            nombre_item VARCHAR(150),
                            cantidad INT,
                            categoria VARCHAR(100)
);

INSERT INTO inventario (nombre_item, cantidad, categoria) VALUES
                                                              ('Cable de Red RJ45', 100, 'Conectividad'),
                                                              ('Disco Duro SSD 1TB', 50, 'Almacenamiento'),
                                                              ('Router Wi-Fi AC1200', 20, 'Redes'),
                                                              ('Licencia MS Office 2024', 30, 'Software'),
                                                              ('Teclado y Mouse Inalámbrico', 40, 'Periféricos'),
                                                              ('Impresora Multifuncional Epson', 10, 'Hardware'),
                                                              ('Servidor Dell PowerEdge', 5, 'Servidores'),
                                                              ('Switch Gigabit 24 Puertos', 15, 'Redes'),
                                                              ('Monitor LED 24 pulgadas', 25, 'Hardware'),
                                                              ('Antivirus empresarial', 20, 'Software');

-- 10. pago
CREATE TABLE pago (
                      id_pago INT PRIMARY KEY AUTO_INCREMENT,
                      id_programacion INT,
                      monto DECIMAL(10,2),
                      monto_adicional DECIMAL(10,2),
                      total_pago DECIMAL(10,2),
                      fecha_ingreso DATE,
                      metodo_pago VARCHAR(50),
                      estado_pago VARCHAR(15) DEFAULT 'Pendiente',
                      observaciones TEXT,
                      FOREIGN KEY (id_programacion) REFERENCES programar_servicio(id_programacion)
);

INSERT INTO pago (id_programacion, monto, monto_adicional, fecha_ingreso, metodo_pago, observaciones) VALUES
                                                                                                          (1, 500.00, 0.00, '2025-06-03', 'Transferencia Bancaria', 'Pago por mantenimiento de red.'),
                                                                                                          (2, 600.00, 0.00, '2025-06-07', 'Tarjeta de Crédito', 'Adelanto desarrollo web.'),
                                                                                                          (3, 200.00, 0.00, '2025-06-13', 'Efectivo', 'Pago por soporte técnico.'),
                                                                                                          (4, 800.00, 0.00, '2025-06-15', 'Transferencia Bancaria', 'Pago final consultoría SEO.'),
                                                                                                          (5, 200.00, 0.00, '2025-06-17', 'Cheque', 'Adelanto auditoría.'),
                                                                                                          (6, 500.00, 50.00, '2025-06-20', 'Transferencia Bancaria', 'Pago por instalación de software y cargo adicional por configuración remota.'),
                                                                                                          (7, 600.00, 0.00, '2025-07-22', 'Tarjeta de Crédito', 'Pago por capacitación.'),
                                                                                                          (8, 300.00, 0.00, '2025-06-24', 'Efectivo', 'Adelanto diseño BD.'),
                                                                                                          (9, 300.00, 0.00, '2025-06-27', 'Transferencia Bancaria', 'Pago por soporte eventos.'),
                                                                                                          (10, 750.00, 0.00, '2025-06-30', 'Tarjeta de Crédito', 'Adelanto ciberseguridad.');


-- 11. reporte
CREATE TABLE reporte (
                         id_reporte INT PRIMARY KEY AUTO_INCREMENT,
                         anio INT,
                         mes INT,
                         monto_total DECIMAL(10,2),
                         servicios_atendidos INT,
                         fecha_generado DATE
);

INSERT INTO reporte (anio, mes, monto_total, servicios_atendidos, fecha_generado) VALUES
                                                                                      (2025, 1, 15000.00, 25, '2025-02-01'),
                                                                                      (2025, 2, 18000.50, 30, '2025-03-01'),
                                                                                      (2025, 3, 22000.75, 35, '2025-04-01'),
                                                                                      (2025, 4, 19500.20, 28, '2025-05-01'),
                                                                                      (2025, 5, 25000.00, 40, '2025-06-01'),
                                                                                      (2024, 12, 17000.00, 27, '2025-01-01'),
                                                                                      (2024, 11, 16000.00, 26, '2024-12-01'),
                                                                                      (2024, 10, 14000.00, 23, '2024-11-01'),
                                                                                      (2024, 9, 13000.00, 22, '2024-10-01'),
                                                                                      (2024, 8, 12000.00, 20, '2024-09-01');