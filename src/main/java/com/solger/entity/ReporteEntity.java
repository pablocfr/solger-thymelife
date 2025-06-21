package com.solger.entity;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDate;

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
