package com.solger.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Data
@Entity
@Table(name = "programar_servicio")
public class ProgramarServicioEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_programacion")
    private Integer idProgramarServicio;

    @ManyToOne
    @JoinColumn(name = "id_servicio")
    private DetalleServicioEntity detalleServicio;

    @Column(name = "fecha_programacion")
    private LocalDate fecha;

    @ManyToOne
    @JoinColumn(name = "id_trabajador")
    private UsuarioEntity usuario;

    @Column(name = "estado_servicio")
    private String estadoServicio;

    @Column(name = "observaciones")
    private String observaciones;
}
