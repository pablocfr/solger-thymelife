package com.solger.controller;

import com.solger.DTO.ClientesDTO;
import com.solger.entity.ClienteEntity;
import com.solger.entity.DistritoEntity;
import com.solger.service.ClienteService;
import com.solger.service.DistritoService;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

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
    public String listarClientes(@RequestParam(required = false) Integer distrito, Model model, HttpSession session) {

        if (session.getAttribute("usuario") == null) {
            return "redirect:/auth/login";
        }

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

    @GetMapping("/pdf")
    public void generarPDFClientes(HttpServletResponse response) {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();

        try {
            // Obtener la lista de clientes
            List<ClienteEntity> clientes = clienteService.listarClientes();

            // Convertir a DTO si es necesario
            List<ClientesDTO> clienteDTOs = clientes.stream()
                    .map(c -> new ClientesDTO(
                            c.getIdCliente(),
                            c.getDistrito().getNombre(),
                            c.getNombreApellido(),
                            c.getRazonSocial(),
                            c.getRuc(),
                            c.getDireccion(),
                            c.getCorreo(),
                            c.getTelefono(),
                            c.getGiroNegocio()
                    )).collect(Collectors.toList());

            // Preparar Jasper
            InputStream jrxmlStream = getClass().getResourceAsStream("/templates/Clientes.jrxml");
            JasperReport jasperReport = JasperCompileManager.compileReport(jrxmlStream);
            JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(clienteDTOs);
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, new HashMap<>(), dataSource);

            // Exportar PDF a memoria
            JasperExportManager.exportReportToPdfStream(jasperPrint, baos);

            // Enviar a respuesta
            if (!response.isCommitted()) {
                response.setContentType("application/pdf");
                response.setHeader("Content-Disposition", "inline; filename=clientes.pdf");
                response.setContentLength(baos.size());

                ServletOutputStream out = response.getOutputStream();
                baos.writeTo(out);
                out.flush();
                out.close();
            }

        } catch (Exception e) {
            e.printStackTrace();
            if (!response.isCommitted()) {
                throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Error al generar el PDF: " + e.getMessage());
            }
        }
    }

}
