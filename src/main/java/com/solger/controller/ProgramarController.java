package com.solger.controller;

import com.solger.entity.ProgramarServicioEntity;
import com.solger.service.ProgramarServicioService;
import com.solger.service.UsuarioService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Date;

/**
 * Controlador para la gestión de la programación de servicios.
 * Permite listar, editar y actualizar programaciones de servicios.
 */
@Controller
@RequestMapping("/programar")
public class ProgramarController {

    // Inyección del servicio de programación de servicios.
    @Autowired
    private ProgramarServicioService serviceProgramar;

    @Autowired
    private UsuarioService usuarioService;
    /**
     * Muestra la lista de todos los servicios programados.
     * Carga la lista en el modelo para su visualización en la vista correspondiente.
     *
     * @param model Modelo para pasar datos a la vista.
     * @return Nombre de la vista de servicios programados.
     */
    @GetMapping("/inicio")
    public String inicioServicioProgramados(Model model, HttpSession session)
    {
        if (session.getAttribute("usuario") == null) {
            return "redirect:/auth/login";
        }
        // Agrega la lista de servicios programados al modelo.
        model.addAttribute("serviciosProgramados", serviceProgramar.listarProgramacionServicios());
        return "/view/programacion/servicio_programar";
    }

    /**
     * Muestra el formulario para editar una programación de servicio específica.
     * Busca la programación por su ID y la pasa a la vista de edición.
     *
     * @param id    ID de la programación a editar.
     * @param model Modelo para pasar datos a la vista.
     * @return Nombre de la vista de edición de programación.
     */
    @GetMapping("/editar/{id}")
    public String editarProgramacionGet(@PathVariable ("id") Integer id, Model model){
        // Obtiene la programación por ID y la agrega al modelo.
        ProgramarServicioEntity programado = serviceProgramar.obtenerServicioPorId(id);
        model.addAttribute("usuario", usuarioService.listarUsuariosPorRol());
        model.addAttribute("servicio", programado);
        return "/view/programacion/editar_programacion";
    }

    /**
     * Recibe los datos editados de una programación de servicio y los actualiza en la base de datos.
     * Redirige a la lista de servicios programados tras la actualización.
     *
     * @param servicio Entidad ProgramarServicioEntity editada.
     * @return Redirección a la vista de inicio de servicios programados.
     */
    @PostMapping ("/editar")
    public String editarProgramacionPost(@ModelAttribute ("servicio") ProgramarServicioEntity servicio) {
        // Actualiza la programación con los nuevos datos.
        serviceProgramar.actualizarProgramacion(servicio);
        return "redirect:/programar/inicio";
    }

    @GetMapping("/filtrar-fecha")
    public String filtrarProgramacion(@RequestParam("fechaInicio") @DateTimeFormat(pattern = "yyyy-MM-dd") Date fechaInicio,
                                      @RequestParam("fechaFinal") @DateTimeFormat(pattern = "yyyy-MM-dd") Date fechaFinal,
                                      Model model) {
        // Filtra las programaciones por fecha y las agrega al modelo.
        model.addAttribute("serviciosProgramados", serviceProgramar.listarProgramacionPorFecha(fechaInicio, fechaFinal));
        return "/view/programacion/servicio_programar";
    }

    @PostMapping("/cancelar/{id}")
    public String cancelarProgramacion(@PathVariable("id") Integer id) {
        // Cancela la programación de servicio por ID.
        serviceProgramar.cancelarProgramacion(id);
        return "redirect:/programar/inicio";
    }
}
