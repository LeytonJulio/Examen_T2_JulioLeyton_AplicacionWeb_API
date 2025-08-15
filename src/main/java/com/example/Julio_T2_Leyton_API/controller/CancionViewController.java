package com.example.Julio_T2_Leyton_API.controller;

import com.example.Julio_T2_Leyton_API.entity.Artista;
import com.example.Julio_T2_Leyton_API.entity.Cancion;
import com.example.Julio_T2_Leyton_API.service.ArtistaService;
import com.example.Julio_T2_Leyton_API.service.CancionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/canciones")
public class CancionViewController {

    private final CancionService cancionService;
    private final ArtistaService artistaService;

    public CancionViewController(CancionService cancionService, ArtistaService artistaService) {
        this.cancionService = cancionService;
        this.artistaService = artistaService;
    }

    @GetMapping("/lista")
    public String listarCanciones(Model model) {
        model.addAttribute("canciones", cancionService.listar());
        return "canciones/lista";
    }

    @GetMapping("/form")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("cancion", new Cancion());
        model.addAttribute("artistas", artistaService.listar());
        return "canciones/form";
    }

    @PostMapping("/form")
    public String guardarCancion(@ModelAttribute Cancion cancion, @RequestParam("artistaId") Integer artistaId) {
        Artista artista = artistaService.obtener(artistaId)
                .orElseThrow(() -> new RuntimeException("Artista no encontrado"));
        cancion.setArtista(artista);
        cancionService.crear(cancion);
        return "redirect:/canciones/lista";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarCancion(@PathVariable Integer id) {
        cancionService.eliminar(id);
        return "redirect:/canciones/lista";
    }
}
