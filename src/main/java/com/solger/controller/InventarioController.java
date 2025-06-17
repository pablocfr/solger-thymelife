package com.solger.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/inventario")
public class InventarioController {
    @GetMapping("/inicio")
    public String paginaInventario() {
        return "view/inventario";
    }
}
