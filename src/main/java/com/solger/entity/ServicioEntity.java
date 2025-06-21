package com.solger.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Data
@Entity
@Table(name = "servicio")
public class ServicioEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_servicio")
    private Integer idServicio;

    @ManyToOne
    @JoinColumn(name = "id_cliente")
    private ClienteEntity cliente;

    @ManyToOne
    @JoinColumn(name = "id_tipo_servicio")
    private TipoServicioEntity tipoServicio;

    @Column(name = "estado")
    private String estado;

    @Column(name = "fecha_contratacion")
    private LocalDate fechaContratacion;

    @Column(name = "fecha_realizacion")
    private LocalDate fechaRealizacion;

    @Column(name = "fecha_inicio_documento")
    private LocalDate fechaInicioDocumento;

    @Column(name = "fecha_vencimiento")
    private LocalDate fechaVencimiento;

    @Column(name = "monto_cobrado")
    private Double montoCobrado;

    @Column(name = "adelanto")
    private Double adelanto;

    @Column(name = "observaciones")
    private String observaciones;

    @Column(name = "informacion_adicional")
    private String informacionAdicional;
}
