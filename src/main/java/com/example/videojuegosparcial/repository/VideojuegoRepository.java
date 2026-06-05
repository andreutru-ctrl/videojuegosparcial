package com.example.videojuegosparcial.repository;

import com.example.videojuegosparcial.model.Videojuego;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VideojuegoRepository extends JpaRepository<Videojuego, Long> {
}