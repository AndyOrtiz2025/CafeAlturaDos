package com.cafedealtura.cafedealtura.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

@Entity
@Data
@Table(name = "presentacionproducto")
public class PresentacionProducto {

    @Id
    @Column(length = 20)
    private String sku;

    @ManyToOne
    @JoinColumn(name = "tipo_cafe_id", nullable = false)
    private TipoCafe tipoCafe;

    @ManyToOne
    @JoinColumn(name = "categoria_id", nullable = false)
    private Categoria categoria;

    @Column(length = 100)
    private String descripcion;

    @Column(name = "precio_actual", nullable = false, precision = 10, scale = 2)
    private BigDecimal precioActual;

    @Column(nullable = false)
    private Integer stock;
}


