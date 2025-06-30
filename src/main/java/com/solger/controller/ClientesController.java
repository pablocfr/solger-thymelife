package com.solger.controller;

import com.solger.entity.ClienteEntity;
import com.solger.entity.DistritoEntity;
import com.solger.service.ClienteService;
import com.solger.service.DistritoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cliente")
public class ClientesController {

    @Autowired
    private ClienteService clienteService;

    @Autowired
    private DistritoService distritoService;

    /**
     * Muestra la lista de clientes.
     * Si se proporciona un distrito, filtra los clientes por ese distrito.
     * También añade un objeto cliente vacío y la lista de distritos al modelo para el formulario.
     */
    @GetMapping("/inicio")
    public String listarClientes(@RequestParam(required = false) Integer distrito, Model model) {
        if (distrito != null) {
            // Filtra los clientes por distrito si se recibe el parámetro.
            model.addAttribute("clientes", clienteService.obtenerClientePorDistrito(distrito));
        } else {
            // Muestra todos los clientes si no se filtra por distrito.
            model.addAttribute("clientes", clienteService.listarClientes());
        }

        model.addAttribute("cliente", new ClienteEntity()); // Para el formulario de registro/edición.
        model.addAttribute("distritos", distritoService.listarDistritos()); // Para el combo de distritos.

        return "view/clientes";
    }

    /**
     * Registra un nuevo cliente usando los datos recibidos del formulario.
     * Luego redirige a la vista de inicio de clientes.
     */
    @PostMapping("/registrar")
    public String registrarCliente(@ModelAttribute ClienteEntity cliente){
        clienteService.registrarCliente(cliente);

        return "redirect:/cliente/inicio";
    }

    /**
     * Carga los datos de un cliente específico para su edición.
     * Añade la lista de clientes y distritos al modelo, así como el cliente a editar.
     * También activa el modal de edición en la vista.
     */
    @GetMapping("/editar/{id}")
    public String editarCliente(@PathVariable Integer id, Model model) {
        ClienteEntity cliente = clienteService.obtenerClientePorId(id);
        model.addAttribute("clientes", clienteService.listarClientes());
        model.addAttribute("distritos", distritoService.listarDistritos());
        model.addAttribute("cliente", cliente);
        model.addAttribute("abrirModalEditarCliente", true); // Indica a la vista que abra el modal de edición.
        return "view/clientes";
    }

    /**
     * Elimina un cliente por su ID y redirige a la vista de inicio de clientes.
     */
    @GetMapping("/eliminar/{id}")
    String eliminar(@PathVariable Integer id)
    {
        clienteService.eliminarCliente(id);
        return "redirect:/cliente/inicio";
    }
}
