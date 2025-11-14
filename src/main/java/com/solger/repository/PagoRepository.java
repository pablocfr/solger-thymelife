package com.solger.repository;

import com.solger.entity.PagoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PagoRepository extends JpaRepository<PagoEntity, Integer> {


    @Query("SELECT p FROM PagoEntity p WHERE p.programarServicio.detalleServicio.ordenServicio.cliente.idCliente = :idCliente")
    List<PagoEntity> obtenerPagosPorCliente(@Param("idCliente") Integer idCliente);

    @Query("SELECT p FROM PagoEntity p " +
            "WHERE MONTH(p.fechaPago) = MONTH(CURRENT_DATE) " +
            "AND YEAR(p.fechaPago) = YEAR(CURRENT_DATE)")
    List<PagoEntity> obtenerPagosDelMesActual();

    @Query("SELECT p FROM PagoEntity p " +
            "WHERE FUNCTION('YEAR', p.fechaPago) = FUNCTION('YEAR', CURRENT_DATE)")
    List<PagoEntity> obtenerPagosDelAnioActual();

    @Query("SELECT p FROM PagoEntity p " +
            "WHERE FUNCTION('MONTH', p.fechaPago) = :mes " +
            "AND FUNCTION('YEAR', p.fechaPago) = :anio")
    List<PagoEntity> obtenerPagosPorMesYAnio(@Param("mes") int mes, @Param("anio") int anio);
    //Prueba
}
