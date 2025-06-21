package com.solger.service;

import com.solger.entity.InventarioEntity;

import java.util.List;

public interface InventarioService {

    void registrarItem(InventarioEntity item);
    void eliminarItem(InventarioEntity item);
    List<InventarioEntity> listarInventario();
    InventarioEntity obtenerItemPorId(Integer id);
    InventarioEntity actualizarStock(Integer id, Integer cantidad);

}
