package com.example.videojuegosparcial.controller;

import com.example.videojuegosparcial.model.Desarrollador;
import com.example.videojuegosparcial.service.DesarrolladorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/desarrolladores")
public class DesarrolladorController {

    @Autowired
    private DesarrolladorService service;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("desarrolladores", service.listarTodos());
        return "desarrolladores";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("desarrollador", new Desarrollador());
        return "formularioDesarrollador";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Desarrollador desarrollador) {
        service.guardar(desarrollador);
        return "redirect:/desarrolladores";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Desarrollador desarrollador = service.buscarPorId(id);
        model.addAttribute("desarrollador", desarrollador);
        return "formularioDesarrollador";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return "redirect:/desarrolladores";
    }
}