package com.solger.service;

import com.solger.entity.PagoEntity;
import com.solger.entity.ProgramarServicioEntity;

import java.util.List;

public interface PagoService {

    void registrarPago(ProgramarServicioEntity programado);
    void eliminarPago(Integer id);
    PagoEntity obtenerPagoPorId(Integer id);
    PagoEntity obtenerPagoPorCliente(Integer idServicio);
    List<PagoEntity> listarPagos();
    void calcularTotalPago();

}
