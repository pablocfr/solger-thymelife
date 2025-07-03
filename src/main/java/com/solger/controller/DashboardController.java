package com.solger.controller;

import com.solger.entity.DetalleServicioEntity;
import com.solger.entity.PagoEntity;
import com.solger.service.DetalleServicioService;
import com.solger.service.NotificacionService;
import com.solger.service.PagoService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/dashboard")
public class DashboardController {

    @Autowired
    private PagoService pagoService;

    @Autowired
    private DetalleServicioService detalleServicioService;

    @Autowired
    private NotificacionService notificacionService;

    @GetMapping("/inicio")
    public String paginaPrincipal(Model model, HttpSession session) {

        if (session.getAttribute("usuario") == null) {
            return "redirect:/auth/login";
        }
        long totalServicios = detalleServicioService.listarDetallesServicio().size();
        long serviciosPendientes = detalleServicioService.obtenerDetalleServiciosPendientes().size();
        long serviciosVencidos = detalleServicioService.listarDetallesServicio().stream()
                .filter(s -> "Vencido".equals(s.getEstadoServicio()))
                .count();

        int porcentajePendientes = (int) ((double) serviciosPendientes / totalServicios * 100);

        double totalMes = pagoService.obtenerPagosDelMesActual().stream().mapToDouble(PagoEntity::getMonto).sum();
        double totalAnio = pagoService.obtenerPagosDelAnioActual().stream().mapToDouble(PagoEntity::getMonto).sum();

        model.addAttribute("totalMes", totalMes);
        model.addAttribute("totalAnio", totalAnio);
        model.addAttribute("pendientes", serviciosPendientes);
        model.addAttribute("vencidos", serviciosVencidos);
        model.addAttribute("porcentajePendientes", porcentajePendientes);
        model.addAttribute("notificaciones", notificacionService.listarNotificaciones());

        return "view/dashboard";
    }
}
