package com.cafedealtura.cafedealtura.entities;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "direccionenvio")  // 👈 nombre exacto de la tabla en PostgreSQL
@Data
public class DireccionEnvio {

    @Id
    @Column(name = "direccion_id")
    private Integer direccionId;

    @ManyToOne
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;

    @Column(nullable = false, length = 200)
    private String direccion;

    private String departamento;
    private String municipio;
    private String zona;

    @Column(name = "codigo_postal")
    private String codigoPostal;
}


