package com.example.videojuegosparcial.service;

import com.example.videojuegosparcial.model.Plataforma;
import com.example.videojuegosparcial.repository.PlataformaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlataformaService {

    @Autowired
    private PlataformaRepository repository;

    public List<Plataforma> listarTodos() {
        return repository.findAll();
    }

    public Plataforma guardar(Plataforma plataforma) {
        return repository.save(plataforma);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }

    public Plataforma buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }
}