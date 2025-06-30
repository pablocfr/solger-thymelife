package com.solger.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Data
@Table(name = "reporte")
public class ReporteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_reporte")
    private Integer idReporte;

    @Column(name = "anio")
    private int anio;

    @Column(name = "mes")
    private int mes;

    @Column(name = "monto_total")
    private double montoTotal;

    @Column(name = "servicios_atendidos")
    private int servicioAtendidos;

    @Column(name = "fecha_generado")
    private LocalDate fecha;

}
