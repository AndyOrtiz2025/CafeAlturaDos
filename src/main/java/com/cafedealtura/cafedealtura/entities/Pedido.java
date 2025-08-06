package com.cafedealtura.cafedealtura.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
public class Pedido {

    @Id
    @Column(name = "pedido_id")
    private Integer pedidoId;

    @ManyToOne
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;

    @ManyToOne
    @JoinColumn(name = "direccion_id", nullable = false)
    private DireccionEnvio direccionEnvio;

    @Column(name = "fecha_pedido")
    private LocalDateTime fechaPedido;

    private String estado;
}


