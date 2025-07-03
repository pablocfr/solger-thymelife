package com.solger.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrdenServicioDetalleDTO {

    String nombre_apellido;
    String razon_social;
    String direccion;
    String correo;
    String telefono;

    String direccion_servicio;
    Double adelanto;
    String informacion_adicional;


    Integer id_detalle_servicio;
    Integer id_orden_servicio; // 👈 AGREGADO AQUÍ
    String nombre_servicio;
    String estado_servicio;
    Double pago;
    String descripcion;
    Date fecha_realizacion;
    Date fecha_inicio_documento;
    Date fecha_vencimiento;

    Double total_cobrado;
    Integer id_cliente;
    Date fecha_contratacion;

    Integer id_tipo_servicio;
    Integer id_distrito;
    String ruc;
    String giro_negocio;
}

