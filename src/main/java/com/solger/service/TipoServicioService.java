package com.solger.service;

import com.solger.entity.TipoServicioEntity;

import java.util.List;

public interface TipoServicioService {

    List<TipoServicioEntity> listarTipoServicios();
    TipoServicioEntity obtenerTipoServicioPorId(Integer id);

}
