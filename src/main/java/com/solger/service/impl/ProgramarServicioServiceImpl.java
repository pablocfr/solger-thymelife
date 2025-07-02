package com.solger.service.impl;

import com.solger.entity.DetalleServicioEntity;
import com.solger.entity.PagoEntity;
import com.solger.entity.ProgramarServicioEntity;
import com.solger.repository.ProgramarServicioRepository;
import com.solger.service.DetalleServicioService;
import com.solger.service.OrdenServicioService;
import com.solger.service.PagoService;
import com.solger.service.ProgramarServicioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

/**
 * Implementación del servicio para la programación de servicios.
 * Gestiona la creación, cancelación y consulta de programaciones de servicios,
 * así como la sincronización de estados y pagos relacionados.
 */
@Service
public class ProgramarServicioServiceImpl implements ProgramarServicioService {

    // Repositorio para acceder a la entidad ProgramarServicio.
    @Autowired
    private ProgramarServicioRepository repository;

    // Servicio para operaciones sobre detalles de servicio.
    @Autowired
    private DetalleServicioService detalleServicioService;

    // Servicio para operaciones sobre pagos.
    @Autowired
    private PagoService pagoService;

    @Autowired
    private OrdenServicioService ordenServicioService;
    /**
     * Programa un nuevo servicio a partir de un detalle de servicio.
     * Crea una nueva entidad ProgramarServicioEntity, la asocia al detalle,
     * establece la fecha y el estado inicial como "Pendiente", y la guarda en la base de datos.
     *
     * @param detalleServicio Detalle del servicio a programar.
     */
    @Transactional
    @Override
    public ProgramarServicioEntity  programarServicio(DetalleServicioEntity detalleServicio) {

        ProgramarServicioEntity programacion = new ProgramarServicioEntity();

        programacion.setDetalleServicio(detalleServicio);
        programacion.setFecha(detalleServicio.getOrdenServicio().getFechaContratacion());
        programacion.setEstadoServicio("Pendiente");

        // Guarda la programación en la base de datos.
        return repository.save(programacion);
    }

    /**
     * Cancela una programación de servicio y sincroniza el estado del detalle y los pagos asociados.
     * Cambia el estado de la programación y del detalle a "Cancelado" y elimina los pagos relacionados.
     *
     * @param id ID de la programación a cancelar.
     */
    @Override
    public void cancelarProgramacion(Integer id) {
        // Busca la programación por ID, lanza excepción si no existe.
        ProgramarServicioEntity programacion = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Programación no encontrada con ID: " + id));

        // Cambia el estado de la programación a "Cancelado".
        programacion.setEstadoServicio("Cancelado");
        repository.save(programacion);

        // Cambia el estado del detalle de servicio relacionado a "Cancelado".
        Integer idDetalle = programacion.getDetalleServicio().getIdDetalleServicio();
        DetalleServicioEntity detalle = detalleServicioService.obtenerDetallePorId(idDetalle);
        detalle.setEstadoServicio("Cancelado");
        detalleServicioService.actualizarDetalleServicio(detalle);

        // Elimina los pagos asociados a esta programación.
        for(PagoEntity pago : pagoService.listarPagos()){
            if(pago.getProgramarServicio().getIdProgramarServicio().equals(id)) {
                pagoService.eliminarPago(pago.getIdPago());
            }
        }
    }

    @Override
    public void actualizarProgramacion(ProgramarServicioEntity programarServicio) {
        ProgramarServicioEntity programacion = repository.findById(programarServicio.getIdProgramarServicio())
                .orElseThrow(() -> new RuntimeException("Programación no encontrada con ID: " + programarServicio.getIdProgramarServicio()));

        Integer idDetalle = programacion.getDetalleServicio().getIdDetalleServicio();
        DetalleServicioEntity detalle = detalleServicioService.obtenerDetallePorId(idDetalle);

        programacion.setFecha(programarServicio.getFecha());
        programacion.setUsuario(programarServicio.getUsuario());
        programacion.setEstadoServicio(programarServicio.getEstadoServicio());
        programacion.setObservaciones(programarServicio.getObservaciones());

        repository.save(programacion);

        if("En Ejecución".equals(programarServicio.getEstadoServicio())){
            detalle.setEstadoServicio("En Progreso");
            detalleServicioService.actualizarDetalleServicio(detalle);
        } else if("Completado".equals(programarServicio.getEstadoServicio())){
            detalle.setEstadoServicio("Completado");
            detalleServicioService.actualizarDetalleServicio(detalle);
        } else if("Cancelado".equals(programarServicio.getEstadoServicio())){
            detalle.setEstadoServicio("Cancelado");
            detalleServicioService.actualizarDetalleServicio(detalle);
        }
    }

    /**
     * Obtiene una programación de servicio por su ID.
     *
     * @param id ID de la programación.
     * @return Entidad ProgramarServicioEntity encontrada.
     */
    @Override
    public ProgramarServicioEntity obtenerServicioPorId(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Servicio no encontrado con ID: " + id));
    }

    /**
     * Lista todas las programaciones de servicios existentes.
     *
     * @return Lista de programaciones.
     */
    @Override
    public List<ProgramarServicioEntity> listarProgramacionServicios() {
        return repository.findAll();
    }

    /**
     * Lista las programaciones de servicios filtradas por un rango de fechas.
     *
     * @param fechainicio Fecha de inicio del rango.
     * @param fechafin    Fecha de fin del rango.
     * @return Lista de programaciones dentro del rango.
     */
    @Override
    public List<ProgramarServicioEntity> listarProgramacionPorFecha(Date fechainicio, Date fechafin) {
        return repository.findByFechaBetween(fechainicio, fechafin);
    }

    // ...fin de la clase...
}
