package com.example.videojuegosparcial.controller;

import com.example.videojuegosparcial.model.Videojuego;
import com.example.videojuegosparcial.service.VideojuegoService;
import com.example.videojuegosparcial.service.DesarrolladorService;
import com.example.videojuegosparcial.service.CategoriaService;
import com.example.videojuegosparcial.service.PlataformaService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class VideojuegoController {

    @Autowired
    private VideojuegoService service;

    @Autowired
    private DesarrolladorService desarrolladorService;

    @Autowired
    private CategoriaService categoriaService;

    @Autowired
    private PlataformaService plataformaService;

    @GetMapping("/")
    public String listar(Model model) {
        model.addAttribute("videojuegos", service.listarTodos());
        return "index";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("videojuego", new Videojuego());
        model.addAttribute("desarrolladores", desarrolladorService.listarTodos());
        model.addAttribute("categorias", categoriaService.listarTodos());
        model.addAttribute("plataformas", plataformaService.listarTodos());
        return "formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Videojuego videojuego) {
        service.guardar(videojuego);
        return "redirect:/";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Videojuego videojuego = service.buscarPorId(id);

        model.addAttribute("videojuego", videojuego);
        model.addAttribute("desarrolladores", desarrolladorService.listarTodos());
        model.addAttribute("categorias", categoriaService.listarTodos());
        model.addAttribute("plataformas", plataformaService.listarTodos());

        return "formulario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return "redirect:/";
    }
}