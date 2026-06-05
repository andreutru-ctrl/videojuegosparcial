package com.example.videojuegosparcial.service;

import com.example.videojuegosparcial.model.Categoria;
import com.example.videojuegosparcial.repository.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository repository;

    public List<Categoria> listarTodos() {
        return repository.findAll();
    }

    public Categoria guardar(Categoria categoria) {
        return repository.save(categoria);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }

    public Categoria buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }
}