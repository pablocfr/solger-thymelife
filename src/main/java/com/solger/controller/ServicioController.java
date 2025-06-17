package com.solger.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/servicio")
public class ServicioController {

    @GetMapping("/registrar")
    public String paginaRegistrar() {
        return "view/servicio_registrar";
    }

    @GetMapping("/historial")
    public String paginaHistorial() {
        return "view/servicio_historial";
    }

    @GetMapping("/programar")
    public String paginaProgramar() {
        return "view/servicio_programar";
    }
}
