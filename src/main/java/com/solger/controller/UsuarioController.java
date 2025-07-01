package com.solger.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/empleados")
public class UsuarioController {

    @GetMapping("/inicio")
    public String inicioUsuario(){
        return "/view/empleados";
    }
}
