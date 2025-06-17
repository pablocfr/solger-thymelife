package com.solger.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/cliente")
public class ClientesController {

    @GetMapping("/inicio")
    public String paginaCliente() {
        return "view/clientes";
    }
}
