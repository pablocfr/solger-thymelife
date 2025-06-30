package com.solger.controller;

import com.solger.entity.ClienteEntity;
import com.solger.entity.DetalleServicioEntity;
import com.solger.entity.OrdenServicioEntity;
import com.solger.entity.TipoServicioEntity;
import com.solger.service.ClienteService;
import com.solger.service.DetalleServicioService;
import com.solger.service.OrdenServicioService;
import com.solger.service.TipoServicioService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Controller
@RequestMapping("/servicio")
@SessionAttributes("ordenWizard")
public class ServicioController {

    @Autowired
    private ClienteService clienteService;

    @Autowired
    private DetalleServicioService detalleServicioService;

    @Autowired
    private TipoServicioService tipoServicioService;

    @Autowired
    private OrdenServicioService ordenServicioService;

    /**
     * Inicializa el objeto OrdenServicioEntity en la sesión.
     * Este método se ejecuta antes de cualquier petición que use @SessionAttributes("ordenWizard").
     */
    @ModelAttribute("ordenWizard")
    public OrdenServicioEntity ordenWizard(){
        OrdenServicioEntity orden = new OrdenServicioEntity();
        // Se inicializa la lista de detalles vacía para la orden.
        orden.setDetalles(new ArrayList<>());
        return orden;
    }

    // Paso 1: Seleccionar cliente

    /**
     * Muestra la vista para seleccionar un cliente.
     * @param model Modelo para pasar la lista de clientes a la vista.
     * @return Nombre de la vista.
     */
    @GetMapping("/cliente")
    public String paso1Cliente(Model model) {
        // Se añade la lista de clientes al modelo para mostrar en la vista.
        model.addAttribute("clientes", clienteService.listarClientes());
        return "view/registro/1registrar_cliente";
    }

    /**
     * Recibe el ID del cliente seleccionado y lo asigna a la orden en sesión.
     * @param idCliente ID del cliente seleccionado.
     * @param orden Orden de servicio en sesión.
     * @return Redirección al siguiente paso.
     */
    @PostMapping("/cliente")
    public String seleccionarCliente(@RequestParam("clienteId") Integer idCliente,
                                     @ModelAttribute("ordenWizard") OrdenServicioEntity orden) {
        // Se obtiene el cliente por su ID y se asigna a la orden.
        ClienteEntity cliente = clienteService.obtenerClientePorId(idCliente);
        orden.setCliente(cliente);
        return "redirect:/servicio/orden";
    }

    // Paso 2: Seleccionar ordenes de servicio

    /**
     * Muestra la vista para registrar la orden de servicio.
     * @param model Modelo para la vista.
     * @return Nombre de la vista.
     */
    @GetMapping("/orden")
    public String paso2Orden(Model model) {
        // Simplemente retorna la vista para registrar la orden.
        return "view/registro/2registrar_orden";
    }

    /**
     * Recibe los datos de la orden y los asigna al objeto en sesión.
     * @param direccionServicio Dirección donde se realizará el servicio.
     * @param adelanto Monto de adelanto.
     * @param informacionAdicional Información adicional.
     * @param orden Orden de servicio en sesión.
     * @return Redirección al siguiente paso.
     */
    @PostMapping("/orden")
    public String crearOrden(@RequestParam("direccionServicio") String direccionServicio,
                             @RequestParam("adelanto") Double adelanto,
                             @RequestParam("informacionAdicional") String informacionAdicional,
                             @RequestParam("fechaContratacion") @DateTimeFormat(pattern = "yyyy-MM-dd") Date fechaContratacion,
                             @ModelAttribute("ordenWizard") OrdenServicioEntity orden) {

        // Se asignan los datos recibidos a la orden en sesión.
        orden.setDireccionServicio(direccionServicio);
        orden.setAdelanto(adelanto);
        orden.setInformacionAdicional(informacionAdicional);
        orden.setFechaContratacion(fechaContratacion);

        return "redirect:/servicio/servicios";
    }

    // Paso 2: Seleccionar servicios

    /**
     * Muestra la vista para seleccionar los tipos de servicios a agregar a la orden.
     * @param model Modelo para pasar la lista de tipos de servicios.
     * @return Nombre de la vista.
     */
    @GetMapping("/servicios")
    public String paso2TipoServicio(Model model) {
        // Se añade la lista de tipos de servicios al modelo para mostrar en la vista.
        model.addAttribute("tiposServicios", tipoServicioService.listarTipoServicios());
        return "view/registro/3registrar_servicio";
    }

    /**
     * Agrega un detalle de servicio a la orden en sesión.
     * @param idTipoServicio ID del tipo de servicio.
     * @param estadoServicio Estado del servicio.
     * @param pago Monto a pagar por el servicio.
     * @param fechaRealizacion Fecha de realización del servicio.
     * @param fechaInicioDocumento Fecha de inicio del documento.
     * @param fechaVencimiento Fecha de vencimiento del documento.
     * @param descripcion Descripción del servicio.
     * @param informacionAdicional Información adicional.
     * @param orden Orden de servicio en sesión.
     * @return Redirección para agregar más servicios.
     */
    @PostMapping("/servicios")
    public String agregarDetalleServicios(@RequestParam("tipoServicioId") Integer idTipoServicio,
                                          @RequestParam("estado") String estadoServicio,
                                          @RequestParam("pago") Double pago,
                                          @RequestParam("fechaRealizacion") @DateTimeFormat(pattern = "yyyy-MM-dd") Date fechaRealizacion,
                                          @RequestParam("fechaInicioDocumento") @DateTimeFormat(pattern = "yyyy-MM-dd") Date fechaInicioDocumento,
                                          @RequestParam("fechaVencimiento") @DateTimeFormat(pattern = "yyyy-MM-dd") Date fechaVencimiento,
                                          @RequestParam("descripcion") String descripcion,
                                          @RequestParam("informacionAdicional") String informacionAdicional,
                                          @ModelAttribute("ordenWizard") OrdenServicioEntity orden) {

        // Se obtiene el tipo de servicio y se crea un nuevo detalle.
        TipoServicioEntity tipoServicio = tipoServicioService.obtenerTipoServicioPorId(idTipoServicio);
        DetalleServicioEntity detalle = new DetalleServicioEntity();

        // Se asignan los datos al detalle y se añade a la orden.
        detalle.setOrdenServicio(orden);
        detalle.setTipoServicio(tipoServicio);
        detalle.setEstadoServicio(estadoServicio);
        detalle.setPago(pago);
        detalle.setFechaRealizacion(fechaRealizacion);
        detalle.setFechaInicioDocumento(fechaInicioDocumento);
        detalle.setFechaVencimiento(fechaVencimiento);
        detalle.setDescripcion(descripcion);
        detalle.setInformacionAdicional(informacionAdicional);

        orden.getDetalles().add(detalle);
        return "redirect:/servicio/servicios";
    }

    /**
     * Elimina un detalle de servicio de la orden en sesión según el índice.
     * @param index Índice del detalle a eliminar.
     * @param orden Orden de servicio en sesión.
     * @return Redirección a la vista de servicios.
     */
    @GetMapping("/eliminar-servicio/{index}")
    public String eliminarServicio(@PathVariable("index") int index,
                                   @ModelAttribute("ordenWizard") OrdenServicioEntity orden) {
        // Se elimina el detalle de la lista según el índice recibido.
        orden.getDetalles().remove(index);
        return "redirect:/servicio/servicios";
    }

    // Paso 3: Confirmar pedido

    /**
     * Muestra el resumen de la orden antes de confirmar.
     * Calcula el total cobrado y lo pasa a la vista.
     * @param session Sesión HTTP para obtener la orden.
     * @param model Modelo para la vista.
     * @return Nombre de la vista o redirección si falta información.
     */
    @GetMapping("/confirmar")
    public String paso3Resumen(HttpSession session, Model model) {
        // Se obtiene la orden de la sesión.
        OrdenServicioEntity orden = (OrdenServicioEntity) session.getAttribute("ordenWizard");

        // Si falta información esencial, se redirige al primer paso.
        if(orden == null || orden.getCliente() == null || orden.getDetalles() == null) {
            return "redirect:/servicio/cliente";
        }

        // Se calcula el total cobrado sumando los pagos de cada detalle.
        double totalCobrado = orden.getDetalles().stream()
                .mapToDouble(DetalleServicioEntity::getPago)
                .sum();

        orden.setTotalCobrado(totalCobrado);

        model.addAttribute("totalCobrado", totalCobrado);
        model.addAttribute("orden", orden);

        return "view/registro/resumen";
    }

    /**
     * Guarda la orden de servicio en la base de datos y limpia la sesión.
     * @param orden Orden de servicio en sesión.
     * @param session Estado de la sesión para finalizarla.
     * @return Redirección a la confirmación.
     */
    @PostMapping("/guardar")
    public String guardarOrden(@ModelAttribute("ordenWizard") OrdenServicioEntity orden,
                               SessionStatus session) {
        // Si la orden no tiene cliente o detalles, se redirige al primer paso.
        if (orden.getCliente() == null || orden.getDetalles().isEmpty()) {
            return "redirect:/servicio/cliente";
        }

        // Guardar la orden de servicio en la base de datos.
        ordenServicioService.registrarServicio(orden);

        // Nota: la sesión no se limpia aquí, se hace en cerrarSesion.

        return "redirect:/servicio/confirmar";
    }

    /**
     * Cierra la sesión del wizard y redirige al historial.
     * @param session Estado de la sesión.
     * @return Redirección al historial de servicios.
     */
    @PostMapping("/cerrar-sesion")
    public String cerrarSesion(SessionStatus session) {
        // Limpia la sesión de la orden.
        session.setComplete();
        return "redirect:/servicio/historial"; // Asume que esta URL existe
    }

    /**
     * Muestra el historial de servicios y actualiza el estado a "Vencido" si corresponde.
     * @param model Modelo para la vista.
     * @return Nombre de la vista del historial.
     */
    @GetMapping("/historial")
    @Transactional
    public String historialServicios(Model model) {
        // Se obtiene la lista de todos los detalles de servicio.
        List<DetalleServicioEntity> lista = detalleServicioService.listarDetallesServicio();
        LocalDate hoy = LocalDate.now();

        // Se verifica si algún servicio ha vencido y actualiza su estado.
        for (DetalleServicioEntity detalle : lista) {
            java.sql.Date fechaSQL = (java.sql.Date) detalle.getFechaVencimiento();

            if (fechaSQL != null) {
                LocalDate fechaVenc = fechaSQL.toLocalDate();

                if (!fechaVenc.isAfter(hoy) && !"Vencido".equals(detalle.getEstadoServicio())) {
                    detalleServicioService.actualizarEstado(detalle.getIdDetalleServicio(), "Vencido");
                    detalle.setEstadoServicio("Vencido");
                }
            }
        }

        model.addAttribute("ordenes", lista);
        return "view/servicio_historial";
    }

    /**
     * Filtra y muestra solo los servicios vencidos en el historial.
     * @param model Modelo para la vista.
     * @return Nombre de la vista del historial.
     */
    @GetMapping("/filtrar-vencidos")
    public String historialServiciosVencidos(Model model) {
        model.addAttribute("ordenes", detalleServicioService.obtenerDetalleServiciosVencidos());
        return "view/servicio_historial"; // Nombre de la vista para mostrar el historial
    }

    /**
     * Filtra y muestra solo los servicios pendientes en el historial.
     * @param model Modelo para la vista.
     * @return Nombre de la vista del historial.
     */
    @GetMapping("/filtrar-pendientes")
    public String historialServiciosPendientes(Model model) {
        model.addAttribute("ordenes", detalleServicioService.obtenerDetalleServiciosPendientes());
        return "view/servicio_historial"; // Nombre de la vista para mostrar el historial
    }

    /**
     * Elimina un detalle de servicio por su ID.
     * @param id ID del detalle a eliminar.
     * @return Redirección al historial de servicios.
     */
    @GetMapping("/editar/{id}")
    public String editarServicio(@PathVariable ("id") Integer id, Model model) {
        DetalleServicioEntity detalleServicio = detalleServicioService.obtenerDetallePorId(id);
        model.addAttribute("tiposServicios", tipoServicioService.listarTipoServicios());
        model.addAttribute("servicio", detalleServicio);
        return "view/registro/editar_servicio";
    }
}
