package com.solger.controller;

import com.solger.entity.DetalleServicioEntity;
import com.solger.entity.PagoEntity;
import com.solger.entity.ProgramarServicioEntity;
import com.solger.service.DetalleServicioService;
import com.solger.service.PagoService;
import com.solger.service.ProgramarServicioService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/pago")
public class PagosController {

    @Autowired
    private PagoService pagoService;

    @Autowired
    private DetalleServicioService detalleServicioService;

    @Autowired
    private ProgramarServicioService programarServicioService;

    @GetMapping("/inicio")
    public String paginaPago(Model model, HttpSession session) {

        if (session.getAttribute("usuario") == null) {
            return "redirect:/auth/login";
        }

        model.addAttribute("pagos", pagoService.listarPagos());
        return "view/pagos";
    }

    @GetMapping("/editar/{id}")
    public String actualizarPago(@PathVariable ("id") Integer id, Model model) {

        PagoEntity pago = pagoService.obtenerPagoPorId(id);
        model.addAttribute("pago", pago);
        return "view/pago/editar_pago";
    }

    @PostMapping ("/editar")
    public String actualizarPagoPost(@ModelAttribute ("pago") PagoEntity pago) {
        pagoService.actualizarPago(pago);

        Integer servicioProgramado =  pago.getProgramarServicio().getIdProgramarServicio();
        Integer detalleServicio = pago.getProgramarServicio().getDetalleServicio().getIdDetalleServicio();

        ProgramarServicioEntity programado = programarServicioService.obtenerServicioPorId(servicioProgramado);
        DetalleServicioEntity detalle = detalleServicioService.obtenerDetallePorId(detalleServicio);

        if("Pagado".equals(pago.getEstado())){
            programado.setEstadoServicio("Completado");
            programarServicioService.actualizarProgramacion(programado);
            detalle.setEstadoServicio("Completado");
            detalleServicioService.actualizarDetalleServicio(detalle);
        }

        return "redirect:/pago/inicio";
    }
}
