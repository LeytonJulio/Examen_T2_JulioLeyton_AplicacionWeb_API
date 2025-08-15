package com.example.Julio_T2_Leyton_API.controller;

import com.example.Julio_T2_Leyton_API.service.ReporteService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;
import java.util.List;
import com.example.Julio_T2_Leyton_API.dto.CancionReporteDTO;

@Controller
public class ReporteViewController {

    private final ReporteService service;

    public ReporteViewController(ReporteService service) {
        this.service = service;
    }

    @GetMapping("/reportes/genero")
    public String cancionesPorGenero(@RequestParam String genero, Model model) {
        model.addAttribute("genero", genero);
        model.addAttribute("canciones", service.cancionesPorGenero(genero));
        return "reportes/porGenero";  // templates/reportes/porGenero.html
    }


    @GetMapping("/reportes/generos")
    public String reporteTodosLosGeneros(Model model) {
        Map<String, List<CancionReporteDTO>> datos = service.reportePorTodosLosGeneros();
        model.addAttribute("datos", datos);
        return "reportes/todosGeneros";
    }



}
