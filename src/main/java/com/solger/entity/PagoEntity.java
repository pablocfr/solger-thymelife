package com.solger.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.Date;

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

    @Column(name = "total_pago")
    private Double totalPago;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Temporal(TemporalType.DATE)
    @Column(name = "fecha_ingreso")
    private Date fechaPago;

    @Column(name = "metodo_pago")
    private String metodoPago;

    @Column(name = "estado_pago")
    private String estado;

    @Column(name = "observaciones")
    private String observaciones;
}
