package com.example.videojuegosparcial.controller;

import com.example.videojuegosparcial.model.Plataforma;
import com.example.videojuegosparcial.service.PlataformaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class PlataformaController {

    @Autowired
    private PlataformaService service;

    @GetMapping("/plataformas")
    public String listar(Model model) {
        model.addAttribute("plataformas", service.listarTodos());
        return "plataforma-index";
    }

    @GetMapping("/plataformas/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("plataforma", new Plataforma());
        return "plataforma-formulario";
    }

    @PostMapping("/plataformas/guardar")
    public String guardar(@ModelAttribute Plataforma plataforma) {
        service.guardar(plataforma);
        return "redirect:/plataformas";
    }

    @GetMapping("/plataformas/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("plataforma", service.buscarPorId(id));
        return "plataforma-formulario";
    }

    @GetMapping("/plataformas/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return "redirect:/plataformas";
    }
}