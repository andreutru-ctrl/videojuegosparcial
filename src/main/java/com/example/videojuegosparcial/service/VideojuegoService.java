package com.example.videojuegosparcial.service;

import com.example.videojuegosparcial.model.Videojuego;
import com.example.videojuegosparcial.repository.VideojuegoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VideojuegoService {

    @Autowired
    private VideojuegoRepository repository;

    public List<Videojuego> listarTodos() {
        return repository.findAll();
    }

    public Videojuego guardar(Videojuego videojuego) {
        return repository.save(videojuego);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }

    public Videojuego buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }
}