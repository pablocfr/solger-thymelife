package com.solger.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "inventario")
public class InventarioEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_item")
    private Integer idItem;

    @Column(name = "nombre_item")
    private String nombre;

    @Column(name = "cantidad")
    private int cantidad;

    @Column(name = "categoria")
    private String categoria;
}
