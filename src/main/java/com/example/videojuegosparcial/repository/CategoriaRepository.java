package com.example.videojuegosparcial.repository;

import com.example.videojuegosparcial.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}