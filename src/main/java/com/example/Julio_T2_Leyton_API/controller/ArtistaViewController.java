package com.example.Julio_T2_Leyton_API.controller;

import com.example.Julio_T2_Leyton_API.entity.Artista;
import com.example.Julio_T2_Leyton_API.service.ArtistaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/artistas")
public class ArtistaViewController {

    private final ArtistaService service;

    public ArtistaViewController(ArtistaService service) {
        this.service = service;
    }

    @GetMapping("/lista")
    public String listar(Model model) {
        model.addAttribute("artistas", service.listar());
        return "artistas/lista"; // templates/artistas/lista.html
    }

    @GetMapping("/form")
    public String nuevo(Model model) {
        model.addAttribute("artista", new Artista());
        return "artistas/form";  // templates/artistas/form.html
    }

    @GetMapping("/form/{id}")
    public String editar(@PathVariable Integer id, Model model) {
        Artista artista = service.obtener(id)
                .orElseThrow(() -> new RuntimeException("Artista no encontrado"));
        model.addAttribute("artista", artista);
        return "artistas/form";
    }

    @PostMapping("/form")
    public String guardar(@ModelAttribute Artista artista) {
        if (artista.getId_artista() == null) {
            service.crear(artista);
        } else {
            service.actualizar(artista.getId_artista(), artista);
        }
        return "redirect:/artistas/lista";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id) {
        service.eliminar(id);
        return "redirect:/artistas/lista";
    }
}
