package com.solger.service;

import com.solger.entity.OrdenServicioEntity;

import java.util.List;

public interface OrdenServicioService {

    void registrarServicio(OrdenServicioEntity servicio);
    List<OrdenServicioEntity> listarServicios();
    void eliminarServicio(Integer id);
    OrdenServicioEntity obtenerServicioPorId(Integer id);
    List<OrdenServicioEntity> listarServiciosPorEstadoPendiente();
    List<OrdenServicioEntity> listarServiciosVencidos();
    List<OrdenServicioEntity> listarServiciosPorMesAnio(Integer mes, Integer anio);
}
