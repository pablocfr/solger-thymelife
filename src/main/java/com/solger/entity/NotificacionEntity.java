package com.solger.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.Date;

@Data
@Entity
@Table(name = "notificacion")
public class NotificacionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_notificacion")
    private Integer idNotificacion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_detalle_servicio")
    private DetalleServicioEntity detalleServicio;

    @Column(name = "tipo_notificacion")
    private String tipo;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Temporal(TemporalType.DATE)
    @Column(name = "fecha_notificacion")
    private Date fecha;

    @Column(name = "estado_notificacion")
    private String estado;

    @Column(name = "mensaje")
    private String mensaje;
}
