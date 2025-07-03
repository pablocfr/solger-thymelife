package com.solger.controller;

import com.solger.entity.UsuarioEntity;
import com.solger.service.DetalleServicioService;
import com.solger.service.NotificacionService;
import com.solger.service.UsuarioService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/auth")
public class LoginController {

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private DetalleServicioService detalleServicioService;

    @Autowired
    private NotificacionService notificacionService;

    @GetMapping("/login")
    public String mostrarLogin(Model model) {
        model.addAttribute("usuario", new UsuarioEntity()); // Agrega un objeto UsuarioEntity al modelo para el formulario de login
        return "view/login"; // Retorna el nombre de la vista de login
    }

    @PostMapping("/login")
    public String procesarLogin(@ModelAttribute ("usuario") UsuarioEntity usuarioForm, Model model, HttpSession session) {

        UsuarioEntity usuario = usuarioService.login(usuarioForm.getUsername(), usuarioForm.getPassword());

        if (usuario != null) {
            session.setAttribute("usuario", usuario); // Guarda el usuario en la sesión
            return "redirect:/dashboard/inicio"; // Redirige a la página de mantenimiento
        } else {
            model.addAttribute("error", "Credenciales inválidas"); // Agrega un mensaje de error al modelo
            return "view/login"; // Retorna a la vista de login
        }
    }

    @GetMapping("/logout")
    public String cerrarSesion(HttpSession session) {
        session.invalidate();
        return "redirect:/auth/login";
    }

}
