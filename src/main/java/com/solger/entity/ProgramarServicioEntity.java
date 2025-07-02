package com.solger.entity;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.Date;

@Data
@Entity
@Table(name = "programar_servicio")
public class ProgramarServicioEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_programacion")
    private Integer idProgramarServicio;

    @ManyToOne
    @JoinColumn(name = "id_detalle_servicio")
    private DetalleServicioEntity detalleServicio;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Temporal(TemporalType.DATE)
    @Column(name = "fecha_programacion")
    private Date fecha;

    @ManyToOne
    @JoinColumn(name = "id_trabajador")
    private UsuarioEntity usuario;

    @Column(name = "estado_servicio")
    private String estadoServicio;

    @Column(name = "observaciones")
    private String observaciones;
}
