package com.solger.service.impl;

import com.solger.entity.DetalleServicioEntity;
import com.solger.entity.NotificacionEntity;
import com.solger.repository.NotificacionRepository;
import com.solger.service.DetalleServicioService;
import com.solger.service.NotificacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@Service
public class NotificacionServiceImpl implements NotificacionService {

    @Autowired
    private NotificacionRepository notificacionRepository;

    @Autowired
    private DetalleServicioService detalleServicioService;

    @Override
    public void generarNotificacion(List<DetalleServicioEntity> detalles) {
        for (DetalleServicioEntity detalle : detalles) {

            // Verifica si ya existe una notificación para ese detalle
            boolean yaNotificado = notificacionRepository.existsByDetalleServicioAndTipo(detalle, "Servicio Vencido");

            if (!yaNotificado) {
                NotificacionEntity noti = new NotificacionEntity();
                noti.setDetalleServicio(detalle);
                noti.setTipo("Servicio Vencido");
                noti.setFecha(new Date());
                noti.setEstado("Sin leer");
                noti.setMensaje(
                        "El servicio N° " + detalle.getIdDetalleServicio() +
                                " del cliente " + detalle.getOrdenServicio().getCliente().getNombreApellido() +
                                " (tipo: " + detalle.getTipoServicio().getNombre() + ") ha vencido."
                );
                notificacionRepository.save(noti);
            }
        }
    }


    @Override
    public void cambiarEstadoNotificacion(Integer id, String estado) {

    }

    @Override
    public List<NotificacionEntity> listarNotificaciones() {
        return notificacionRepository.findAll();
    }

    @Override
    public List<NotificacionEntity> listarNotificacionesPorEstado() {
        return List.of();
    }
}
