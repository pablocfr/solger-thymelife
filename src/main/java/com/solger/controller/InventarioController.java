package com.solger.controller;

import com.solger.entity.InventarioEntity;
import com.solger.service.InventarioService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/inventario")
public class InventarioController {

    @Autowired
    private InventarioService inventarioService;

    @GetMapping("/inicio")
    public String paginaInventario(Model model, HttpSession session) {

        if (session.getAttribute("usuario") == null) {
            return "redirect:/auth/login";
        }

        model.addAttribute("productos", inventarioService.listarInventario());
        model.addAttribute("nuevoProducto", new InventarioEntity());
        return "view/inventario";

    }

    @PostMapping("/registrar")
    public String registrarProducto(@ModelAttribute ("producto") InventarioEntity producto) {
        inventarioService.registrarItem(producto);
        return "redirect:/inventario/inicio";
    }

    @GetMapping("/editar/{id}")
    public String editarProducto(@PathVariable Integer id, Model model) {
        InventarioEntity producto = inventarioService.obtenerItemPorId(id);
        model.addAttribute("productos", inventarioService.listarInventario());
        model.addAttribute("nuevoProducto", producto);
        return "view/inventario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarProducto(@PathVariable Integer id) {
        inventarioService.eliminarItem(id);
        return "redirect:/inventario/inicio";
    }

}
