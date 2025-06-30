package com.solger.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "cliente")
public class ClienteEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cliente")
    private Integer idCliente;

    @ManyToOne
    @JoinColumn(name = "id_distrito")
    private DistritoEntity distrito;

    @Column(name = "nombre_apellido", length = 150)
    private String nombreApellido;

    @Column(name = "razon_social", length = 150)
    private String razonSocial;

    @Column(length = 12)
    private String ruc;

    @Column(length = 200)
    private String direccion;

    @Column(length = 50)
    private String telefono;

    @Column(length = 100)
    private String correo;

    @Column(name = "giro_negocio", length = 100)
    private String giroNegocio;

    @Column(name = "estado")
    private boolean estado = true;
}
