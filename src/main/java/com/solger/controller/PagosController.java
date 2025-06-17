package com.solger.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/pago")
public class PagosController {

    @GetMapping("/inicio")
    public String paginaPago() {
        return "view/pagos";
    }
}
