package com.cafedealtura.cafedealtura.entities;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "tipocafe")
public class TipoCafe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "tipo_cafe_id")
    private Integer tipoCafeId;

    @Column(name = "nombre_tipo")
    private String nombre;

    @Column(name = "descripcion")
    private String descripcion;
} 

