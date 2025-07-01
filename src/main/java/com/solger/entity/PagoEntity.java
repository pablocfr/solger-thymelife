package com.solger.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Data
@Entity
@Table(name = "pago")
public class PagoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_pago")
    private Integer idPago;

    @ManyToOne
    @JoinColumn(name = "id_programacion")
    private ProgramarServicioEntity programarServicio;

    @Column(name = "monto")
    private Double monto;

    @Column(name = "monto_adicional")
    private Double montoAdicional;

    @Column(name = "fecha_ingreso")
    private LocalDate fechaPago;

    @Column(name = "metodo_pago")
    private String metodoPago;

    @Column(name = "estado_pago")
    private String estado;

    @Column(name = "observaciones")
    private String observaciones;
}
