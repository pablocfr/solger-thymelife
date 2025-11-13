package com.solger.controller;

import com.solger.DTO.OrdenServicioDetalleDTO;
import com.solger.entity.*;
import com.solger.service.*;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;
import org.springframework.web.server.ResponseStatusException;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Controlador para gestionar el flujo de registro y administración de servicios.
 * Implementa un wizard de pasos para crear una orden de servicio con múltiples detalles,
 * programar servicios, registrar pagos y gestionar el historial.
 */
@Controller
@RequestMapping("/servicio")
@SessionAttributes("ordenWizard")
public class ServicioController {

    // Inyección de dependencias de los servicios necesarios para la lógica de negocio.
    @Autowired
    private ClienteService clienteService;

    @Autowired
    private DetalleServicioService detalleServicioService;

    @Autowired
    private TipoServicioService tipoServicioService;

    @Autowired
    private OrdenServicioService ordenServicioService;

    @Autowired
    private ProgramarServicioService programarServicioService;

    @Autowired
    private PagoService pagoService;

    @Autowired
    private NotificacionService notificacionService;

    /**
     * Inicializa el objeto OrdenServicioEntity en la sesión.
     * Este método se ejecuta antes de cualquier petición que use @SessionAttributes("ordenWizard").
     * Se asegura que la orden tenga una lista de detalles vacía al inicio.
     */
    @ModelAttribute("ordenWizard")
    public OrdenServicioEntity ordenWizard() {
        OrdenServicioEntity orden = new OrdenServicioEntity();
        // Inicializa la lista de detalles vacía para la orden.
        orden.setDetalles(new ArrayList<>());
        return orden;
    }

    // ========================= PASO 1: Seleccionar cliente =========================

    /**
     * Muestra la vista para seleccionar un cliente.
     * Carga la lista de clientes existentes para que el usuario elija.
     *
     * @param model Modelo para pasar la lista de clientes a la vista.
     * @return Nombre de la vista.
     */
    @GetMapping("/cliente")
    public String paso1Cliente(Model model, HttpSession session) {

        if (session.getAttribute("usuario") == null) {
            return "redirect:/auth/login";
        }

        // Añade la lista de clientes al modelo para mostrar en la vista.
        model.addAttribute("clientes", clienteService.listarClientes());
        return "view/registro/1registrar_cliente";
    }

    /**
     * Recibe el ID del cliente seleccionado y lo asigna a la orden en sesión.
     * Permite avanzar al siguiente paso del wizard.
     *
     * @param idCliente ID del cliente seleccionado.
     * @param orden     Orden de servicio en sesión.
     * @return Redirección al siguiente paso.
     */
    @PostMapping("/cliente")
    public String seleccionarCliente(@RequestParam("clienteId") Integer idCliente,
                                     @ModelAttribute("ordenWizard") OrdenServicioEntity orden) {
        // Obtiene el cliente por su ID y lo asigna a la orden.
        ClienteEntity cliente = clienteService.obtenerClientePorId(idCliente);
        orden.setCliente(cliente);
        return "redirect:/servicio/orden";
    }

    // ========================= PASO 2: Registrar datos de la orden =========================

    /**
     * Muestra la vista para registrar los datos generales de la orden de servicio.
     *
     * @param model Modelo para la vista.
     * @return Nombre de la vista.
     */
    @GetMapping("/orden")
    public String paso2Orden(Model model) {
        // Retorna la vista para registrar la orden.
        return "view/registro/2registrar_orden";
    }

    /**
     * Recibe los datos de la orden y los asigna al objeto en sesión.
     * Incluye dirección, adelanto, información adicional y fecha de contratación.
     *
     * @param direccionServicio    Dirección donde se realizará el servicio.
     * @param adelanto             Monto de adelanto.
     * @param informacionAdicional Información adicional.
     * @param fechaContratacion    Fecha de contratación del servicio.
     * @param orden                Orden de servicio en sesión.
     * @return Redirección al siguiente paso.
     */
    @PostMapping("/orden")
    public String crearOrden(@RequestParam("direccionServicio") String direccionServicio,
                             @RequestParam("adelanto") Double adelanto,
                             @RequestParam("informacionAdicional") String informacionAdicional,
                             @RequestParam("fechaContratacion") @DateTimeFormat(pattern = "yyyy-MM-dd") Date fechaContratacion,
                             @ModelAttribute("ordenWizard") OrdenServicioEntity orden) {

        // Asigna los datos recibidos a la orden en sesión.
        orden.setDireccionServicio(direccionServicio);
        orden.setAdelanto(adelanto);
        orden.setInformacionAdicional(informacionAdicional);
        orden.setFechaContratacion(fechaContratacion);

        return "redirect:/servicio/servicios";
    }

    // ========================= PASO 3: Seleccionar y agregar servicios =========================

    /**
     * Muestra la vista para seleccionar los tipos de servicios a agregar a la orden.
     * Permite agregar múltiples servicios a una misma orden.
     *
     * @param model Modelo para pasar la lista de tipos de servicios.
     * @return Nombre de la vista.
     */
    @GetMapping("/servicios")
    public String paso2TipoServicio(Model model) {
        // Añade la lista de tipos de servicios al modelo para mostrar en la vista.
        model.addAttribute("tiposServicios", tipoServicioService.listarTipoServicios());
        return "view/registro/3registrar_servicio";
    }

    /**
     * Agrega un detalle de servicio a la orden en sesión.
     * Permite registrar múltiples detalles (servicios) antes de confirmar la orden.
     *
     * @param idTipoServicio       ID del tipo de servicio.
     * @param estadoServicio       Estado del servicio.
     * @param pago                 Monto a pagar por el servicio.
     * @param fechaRealizacion     Fecha de realización del servicio.
     * @param fechaInicioDocumento Fecha de inicio del documento.
     * @param fechaVencimiento     Fecha de vencimiento del documento.
     * @param descripcion          Descripción del servicio.
     * @param informacionAdicional Información adicional.
     * @param orden                Orden de servicio en sesión.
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

        // Obtiene el tipo de servicio y crea un nuevo detalle.
        TipoServicioEntity tipoServicio = tipoServicioService.obtenerTipoServicioPorId(idTipoServicio);
        DetalleServicioEntity detalle = new DetalleServicioEntity();

        // Asigna los datos al detalle y lo añade a la orden.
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
     * Permite corregir la selección antes de confirmar la orden.
     *
     * @param index Índice del detalle a eliminar.
     * @param orden Orden de servicio en sesión.
     * @return Redirección a la vista de servicios.
     */
    @GetMapping("/eliminar-servicio/{index}")
    public String eliminarServicio(@PathVariable("index") int index,
                                   @ModelAttribute("ordenWizard") OrdenServicioEntity orden) {
        // Elimina el detalle de la lista según el índice recibido.
        orden.getDetalles().remove(index);
        return "redirect:/servicio/servicios";
    }

    // ========================= PASO 4: Confirmar y guardar pedido =========================

    /**
     * Muestra el resumen de la orden antes de confirmar.
     * Calcula el total cobrado sumando los pagos de cada detalle y lo pasa a la vista.
     * Si falta información esencial, redirige al primer paso.
     *
     * @param session Sesión HTTP para obtener la orden.
     * @param model   Modelo para la vista.
     * @return Nombre de la vista o redirección si falta información.
     */
    @GetMapping("/confirmar")
    public String paso3Resumen(HttpSession session, Model model) {
        // Obtiene la orden de la sesión.
        OrdenServicioEntity orden = (OrdenServicioEntity) session.getAttribute("ordenWizard");

        // Si falta información esencial, redirige al primer paso.
        if (orden == null || orden.getCliente() == null || orden.getDetalles() == null) {
            return "redirect:/servicio/cliente";
        }

        // Calcula el total cobrado sumando los pagos de cada detalle.
        double totalCobrado = orden.getDetalles().stream()
                .mapToDouble(DetalleServicioEntity::getPago)
                .sum();

        orden.setTotalCobrado(totalCobrado);

        model.addAttribute("totalCobrado", totalCobrado);
        model.addAttribute("orden", orden);

        return "view/registro/resumen";
    }

    /**
     * Guarda la orden de servicio en la base de datos y programa los servicios asociados.
     * Además, registra los pagos correspondientes a cada programación.
     * No limpia la sesión aquí, se hace en cerrarSesion.
     *
     * @param orden   Orden de servicio en sesión.
     * @param session Estado de la sesión para finalizarla.
     * @return Redirección a la confirmación.
     */
    @PostMapping("/guardar")
    public String guardarOrden(@ModelAttribute("ordenWizard") OrdenServicioEntity orden,
                               SessionStatus session) {
        // Si la orden no tiene cliente o detalles, redirige al primer paso.
        if (orden.getCliente() == null || orden.getDetalles().isEmpty()) {
            return "redirect:/servicio/cliente";
        }

        // Guarda la orden de servicio en la base de datos.
        ordenServicioService.registrarServicio(orden);

        // Programa y registra el pago SOLO de los servicios recién creados
        for (DetalleServicioEntity detalle : orden.getDetalles()) {
            ProgramarServicioEntity programado = programarServicioService.programarServicio(detalle);
            pagoService.registrarPago(programado);
        }

        // Nota: la sesión no se limpia aquí, se hace en cerrarSesion.

        return "redirect:/servicio/confirmar";
    }

    /**
     * Cierra la sesión del wizard y redirige al historial.
     * Limpia la sesión de la orden para evitar datos residuales.
     *
     * @param session Estado de la sesión.
     * @return Redirección al historial de servicios.
     */
    @PostMapping("/cerrar-sesion")
    public String cerrarSesion(SessionStatus session) {
        // Limpia la sesión de la orden.
        session.setComplete();
        return "redirect:/servicio/historial"; // Asume que esta URL existe
    }

    // ========================= HISTORIAL Y FILTROS =========================

    /**
     * Muestra el historial de servicios y actualiza el estado a "Vencido" si corresponde.
     * Si la fecha de vencimiento ya pasó y el estado no es "Vencido", lo actualiza.
     *
     * @param model Modelo para la vista.
     * @return Nombre de la vista del historial.
     */
    @GetMapping("/historial")
    @Transactional
    public String historialServicios(Model model, HttpSession session) {

        if (session.getAttribute("usuario") == null) {
            return "redirect:/auth/login";
        }
        // Actualiza el estado de los servicios vencidos.
        detalleServicioService.actualizarServicioVencidos();
        // Solo se encarga de mostrar la data actualizada
        List<DetalleServicioEntity> lista = detalleServicioService.listarDetallesServicio();
        notificacionService.generarNotificacion(detalleServicioService.obtenerDetalleServiciosVencidos());
        model.addAttribute("ordenes", lista);
        return "view/servicio_historial";
    }

    /**
     * Filtra y muestra solo los servicios vencidos en el historial.
     * Utiliza el servicio para obtener solo los detalles con estado "Vencido".
     *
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
     * Utiliza el servicio para obtener solo los detalles con estado "Pendiente".
     *
     * @param model Modelo para la vista.
     * @return Nombre de la vista del historial.
     */
    @GetMapping("/filtrar-pendientes")
    public String historialServiciosPendientes(Model model) {
        model.addAttribute("ordenes", detalleServicioService.obtenerDetalleServiciosPendientes());
        return "view/servicio_historial"; // Nombre de la vista para mostrar el historial
    }

    @GetMapping("/filtrar-en-progreso")
    public String historialServiciosEnProgreso(Model model) {
        model.addAttribute("ordenes", detalleServicioService.obtenerDetalleServiciosEnProgreso());
        return "view/servicio_historial"; // Nombre de la vista para mostrar el historial
    }

    @GetMapping("/filtrar-fecha-vencimiento")
    public String filtrarFechaVencimiento(@RequestParam("fechaInicio") @DateTimeFormat(pattern = "yyyy-MM-dd") Date fechaInicio,
                                        @RequestParam("fechaFinal") @DateTimeFormat(pattern = "yyyy-MM-dd") Date fechaFinal,
                                        Model model) {
        // Filtra las programaciones por fecha y las agrega al modelo.
        model.addAttribute("ordenes", detalleServicioService.filtrarEntreFechaVencimiento(fechaInicio, fechaFinal));
        return "/view/servicio_historial";
    }

    // ========================= EDICIÓN DE SERVICIOS =========================

    /**
     * Muestra la vista para editar un detalle de servicio específico.
     * Permite modificar los datos de un servicio ya registrado.
     *
     * @param id    ID del detalle a editar.
     * @param model Modelo para la vista.
     * @return Vista de edición del servicio.
     */
    @GetMapping("/editar/{id}")
    public String editarServicio(@PathVariable("id") Integer id, Model model) {
        DetalleServicioEntity detalleServicio = detalleServicioService.obtenerDetallePorId(id);
        model.addAttribute("tiposServicios", tipoServicioService.listarTipoServicios());
        model.addAttribute("servicio", detalleServicio);
        return "view/registro/editar_servicio";
    }

    /**
     * Recibe los datos editados de un detalle de servicio y los actualiza en la base de datos.
     *
     * @param detalle Detalle de servicio editado.
     * @return Redirección al historial de servicios.
     */
    @PostMapping("/editar")
    public String editarServicioPost(@ModelAttribute("servicio") DetalleServicioEntity detalle) {
        detalleServicioService.actualizarDetalleServicio(detalle);
        return "redirect:/servicio/historial"; // O redirige a donde muestres los servicios
    }

    // ========================= VER DE SERVICIOS =========================

    @GetMapping("/ver/{id}")
    public String verServicio(@PathVariable ("id") Integer id, Model model) {
        DetalleServicioEntity detalle = detalleServicioService.obtenerDetallePorId(id);
        model.addAttribute("servicio", detalle);
        return "view/registro/detalle-servicio";
    }

    // ...fin del controlador...

    @GetMapping("/orden/pdf/{id}")
    public void generarPDF(@PathVariable("id") Integer id, HttpServletResponse response) {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();

        try {
            OrdenServicioEntity orden = ordenServicioService.obtenerServicioPorId(id);

            InputStream jrxmlStream = getClass().getResourceAsStream("/templates/OrdenServicio.jrxml");
            JasperReport jasperReport = JasperCompileManager.compileReport(jrxmlStream);

            List<OrdenServicioDetalleDTO> detallesDto = orden.getDetalles().stream()
                    .map(det -> new OrdenServicioDetalleDTO(
                            orden.getCliente().getNombreApellido(),
                            orden.getCliente().getRazonSocial(),
                            orden.getCliente().getDireccion(),
                            orden.getCliente().getCorreo(),
                            orden.getCliente().getTelefono(),

                            orden.getDireccionServicio(),
                            orden.getAdelanto(),
                            orden.getInformacionAdicional(),

                            det.getIdDetalleServicio(),
                            orden.getIdOrdenServicio(),
                            det.getTipoServicio().getNombre(),
                            det.getEstadoServicio(),
                            det.getPago(),
                            det.getDescripcion(),
                            det.getFechaRealizacion(),
                            det.getFechaInicioDocumento(),
                            det.getFechaVencimiento(),

                            orden.getTotalCobrado(),
                            orden.getCliente().getIdCliente(),
                            orden.getFechaContratacion(),

                            det.getTipoServicio().getIdTipoServicio(),
                            orden.getCliente().getDistrito().getId(),
                            orden.getCliente().getRuc(),
                            orden.getCliente().getGiroNegocio()
                    )).collect(Collectors.toList());

            JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(detallesDto);

            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, new HashMap<>(), dataSource);

            // Exportar a memoria
            JasperExportManager.exportReportToPdfStream(jasperPrint, baos);

            // Escribir el PDF al response
            if (!response.isCommitted()) {
                response.setContentType("application/pdf");
                response.setHeader("Content-Disposition", "inline; filename=orden_" + id + ".pdf");
                response.setContentLength(baos.size());

                ServletOutputStream out = response.getOutputStream();
                baos.writeTo(out);
                out.flush();
                out.close();
            }

        } catch (Exception e) {
            e.printStackTrace();
            if (!response.isCommitted()) {
                throw new ResponseStatusException(
                        HttpStatus.INTERNAL_SERVER_ERROR,
                        "Error al generar el PDF: " + e.getMessage()
                );
            }
        }
    }


}
