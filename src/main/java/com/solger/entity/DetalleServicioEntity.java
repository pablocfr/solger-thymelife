package com.solger.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Entity
@Data
@Table(name = "detalle_servicio")
public class DetalleServicioEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_detalle_servicio")
    private Integer idDetalleServicio;

    @ManyToOne
    @JoinColumn(name = "id_orden_servicio")
    private OrdenServicioEntity ordenServicio;

    @ManyToOne
    @JoinColumn(name = "id_tipo_servicio")
    private TipoServicioEntity tipoServicio;

    @Column(name = "estado_servicio", length = 50)
    private String estadoServicio;

    @Column(name = "pago")
    private Double pago;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Temporal(TemporalType.DATE)
    @Column(name = "fecha_realizacion")
    private Date fechaRealizacion;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Temporal(TemporalType.DATE)
    @Column(name = "fecha_inicio_documento")
    private Date fechaInicioDocumento;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Temporal(TemporalType.DATE)
    @Column(name = "fecha_vencimiento")
    private Date fechaVencimiento;

    @Column(name = "descripcion", columnDefinition = "TEXT")
    private String descripcion;

    @Column(name = "informacion_adicional", columnDefinition = "TEXT")
    private String informacionAdicional;

}
