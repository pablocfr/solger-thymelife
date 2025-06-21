package com.solger.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "distrito")
public class DistritoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_distrito")
    private Integer id;

    @Column(name = "nombre_distrito")
    private String nombre;

}
