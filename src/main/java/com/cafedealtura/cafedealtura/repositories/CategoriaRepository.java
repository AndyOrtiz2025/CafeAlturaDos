package com.cafedealtura.cafedealtura.repositories;

import com.cafedealtura.cafedealtura.entities.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Integer> {
}

