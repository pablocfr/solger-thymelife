package com.solger.service;

import com.solger.entity.ServicioEntity;

import java.util.List;

public interface ServicioService {

    void registrarServicio(ServicioEntity servicio);
    List<ServicioEntity> listarServicios();
    void eliminarServicio(Integer id);
    ServicioEntity obtenerServicioPorId(Integer id);
    List<ServicioEntity> listarServiciosPorEstadoPendiente();
    List<ServicioEntity> listarServiciosVencidos();
    List<ServicioEntity> listarServiciosPorMesAnio(Integer mes, Integer anio);
}
