-- ===========================
-- Base de Datos: solger
-- ===========================

CREATE DATABASE IF NOT EXISTS solger;
USE solger;

-- 1. distrito
CREATE TABLE distrito (
                          id_distrito INT PRIMARY KEY AUTO_INCREMENT,
                          nombre_distrito VARCHAR(100) NOT NULL
);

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
                         FOREIGN KEY (id_distrito) REFERENCES distrito(id_distrito)
);

-- 3. tipo_servicio
CREATE TABLE tipo_servicio (
                               id_tipo_servicio INT PRIMARY KEY AUTO_INCREMENT,
                               nombre_servicio VARCHAR(100) NOT NULL
);

-- 4. servicio
CREATE TABLE servicio (
                          id_servicio INT PRIMARY KEY AUTO_INCREMENT,
                          id_cliente INT,
                          id_tipo_servicio INT,
                          estado VARCHAR(50),
                          fecha_contratacion DATE,
                          fecha_inicio_documento DATE,
                          fecha_realizacion DATE,
                          fecha_vencimiento DATE,
                          monto_cobrado DECIMAL(10,2),
                          adelanto DECIMAL(10,2),
                          observaciones TEXT,
                          informacion_adicional TEXT,
                          FOREIGN KEY (id_cliente) REFERENCES cliente(id_cliente),
                          FOREIGN KEY (id_tipo_servicio) REFERENCES tipo_servicio(id_tipo_servicio)
);

-- 5. usuario
CREATE TABLE usuario (
                         id_trabajador INT PRIMARY KEY AUTO_INCREMENT,
                         nombre VARCHAR(150),
                         rol VARCHAR(50),
                         correo VARCHAR(100),
                         activo BOOLEAN
);

-- 6. programar_servicio
CREATE TABLE programar_servicio (
                                    id_programacion INT PRIMARY KEY AUTO_INCREMENT,
                                    id_servicio INT,
                                    id_trabajador INT,
                                    estado_servicio VARCHAR(50),
                                    observaciones TEXT,
                                    FOREIGN KEY (id_servicio) REFERENCES servicio(id_servicio),
                                    FOREIGN KEY (id_trabajador) REFERENCES usuario(id_trabajador)
);

-- 7. notificacion
CREATE TABLE notificacion (
                              id_notificacion INT PRIMARY KEY AUTO_INCREMENT,
                              id_servicio INT,
                              tipo_notificacion VARCHAR(50),
                              fecha_notificacion DATE,
                              estado_notificacion VARCHAR(50),
                              mensaje TEXT,
                              FOREIGN KEY (id_servicio) REFERENCES servicio(id_servicio)
);

-- 8. inventario
CREATE TABLE inventario (
                            id_item INT PRIMARY KEY AUTO_INCREMENT,
                            nombre_item VARCHAR(150),
                            cantidad INT,
                            categoria VARCHAR(100),
);

-- 9. pago
CREATE TABLE pago (
                      id_pago INT PRIMARY KEY AUTO_INCREMENT,
                      id_programacion INT,
                      monto DECIMAL(10,2),
                      monto_adicional DECIMAL(10,2),
                      fecha_ingreso DATE,
                      metodo_pago VARCHAR(50),
                      observaciones TEXT,
                      FOREIGN KEY (id_programacion) REFERENCES programar_servicio(id_programacion)
);

-- 10. reporte
CREATE TABLE reporte (
                         id_reporte INT PRIMARY KEY AUTO_INCREMENT,
                         anio INT,
                         mes INT,
                         monto_total DECIMAL(10,2),
                         servicios_atendidos INT,
                         fecha_generado DATE
);


