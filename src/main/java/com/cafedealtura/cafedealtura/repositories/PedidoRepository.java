package com.cafedealtura.cafedealtura.repositories;

import com.cafedealtura.cafedealtura.entities.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Integer> {
}

