package com.solger.service;

import com.solger.entity.PagoEntity;
import com.solger.entity.ProgramarServicioEntity;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PagoService {

    void registrarPago(ProgramarServicioEntity programado);
    void actualizarPago(PagoEntity pago);
    void eliminarPago(Integer id);
    PagoEntity obtenerPagoPorId(Integer id);
    PagoEntity obtenerPagoPorCliente(Integer idServicio);
    List<PagoEntity> listarPagos();
    Double calcularTotalPago(PagoEntity pago);

    List<PagoEntity> obtenerPagosDelMesActual();
    List<PagoEntity> obtenerPagosDelAnioActual();
    List<PagoEntity> obtenerPagosPorMesYAnio(int mes, int anio);
}
