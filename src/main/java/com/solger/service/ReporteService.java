package com.solger.service;

import com.solger.entity.ReporteEntity;

import java.util.List;

public interface ReporteService {

    void generarReporteServiciosPorCliente(String clienteId);
    void generarReporteServiciosPorFecha(String fechaInicio, String fechaFin);
    void generarReportePagosPorCliente(String clienteId);
    List<ReporteEntity> listarReporteAnual();
    void obtenerTotalPorAnio(int anio);
    void obtenerTotalPorMes(int mes, int anio);

}
