package com.example.videojuegosparcial.service;

import com.example.videojuegosparcial.model.Desarrollador;
import com.example.videojuegosparcial.repository.DesarrolladorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DesarrolladorService {

    @Autowired
    private DesarrolladorRepository repository;

    public List<Desarrollador> listarTodos() {
        return repository.findAll();
    }

    public Desarrollador guardar(Desarrollador desarrollador) {
        return repository.save(desarrollador);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }

    public Desarrollador buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }
}