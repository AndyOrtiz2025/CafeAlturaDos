package com.cafedealtura.cafedealtura.repositories;

import com.cafedealtura.cafedealtura.entities.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Integer> {
}
