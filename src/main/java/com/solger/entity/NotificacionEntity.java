package com.solger.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "notificacion")
public class NotificacionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_notificacion")
    private Integer idNotificacion;

    @ManyToOne
    @JoinColumn(name = "id_detalle_servicio")
    private DetalleServicioEntity detalleServicio;

    @Column(name = "tipo_notificacion")
    private String tipo;

    @Column(name = "fecha_notificacion")
    private LocalDateTime fecha;

    @Column(name = "estado_notificacion")
    private String estado;

    @Column(name = "mensaje")
    private String mensaje;
}
