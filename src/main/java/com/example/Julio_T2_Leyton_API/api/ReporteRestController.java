package com.example.Julio_T2_Leyton_API.api;

import com.example.Julio_T2_Leyton_API.dto.CancionReporteDTO;
import com.example.Julio_T2_Leyton_API.dto.EstadisticasGeneralesDTO;
import com.example.Julio_T2_Leyton_API.dto.TopArtistaDTO;
import com.example.Julio_T2_Leyton_API.service.ReporteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reportes")
@CrossOrigin(origins = "*")
public class ReporteRestController {

    private final ReporteService service;

    public ReporteRestController(ReporteService service) {
        this.service = service;
    }

    // Parte A
    @GetMapping("/genero/{genero}")
    public List<CancionReporteDTO> cancionesPorGenero(@PathVariable String genero) {
        return service.cancionesPorGenero(genero);
    }

    // Parte B (todo en uno)
    @GetMapping("/estadisticas")
    public EstadisticasGeneralesDTO estadisticas() {
        return service.estadisticasGenerales();
    }

    // Parte C
    @GetMapping("/top-artistas/{limite}")
    public List<TopArtistaDTO> topArtistas(@PathVariable int limite) {
        return service.topArtistas(limite);
    }
}
