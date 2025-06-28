package com.solger.service;

import com.solger.entity.PagoEntity;

import java.util.List;

public interface PagoService {

    void registrarPago(PagoEntity pago);
    void eliminarPago(Integer id);
    PagoEntity obtenerPagoPorId(Integer id);
    PagoEntity obtenerPagoPorCliente(Integer idServicio);
    List<PagoEntity> listarPagos();
    void calcularTotalPago();

}
