package com.example.Julio_T2_Leyton_API.service;

import com.example.Julio_T2_Leyton_API.dto.*;
import com.example.Julio_T2_Leyton_API.repository.ArtistaRepository;
import com.example.Julio_T2_Leyton_API.repository.CancionRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class ReporteService {

    private final CancionRepository cancionRepo;
    private final ArtistaRepository artistaRepo;

    public ReporteService(CancionRepository cancionRepo, ArtistaRepository artistaRepo) {
        this.cancionRepo = cancionRepo;
        this.artistaRepo = artistaRepo;
    }

    public List<CancionReporteDTO> cancionesPorGenero(String genero) {
        return cancionRepo.cancionesPorGenero(genero);
    }

    public List<TopArtistaDTO> topArtistas(int limite) {
        List<TopArtistaDTO> lista = cancionRepo.topArtistas();
        return lista.size() > limite ? lista.subList(0, limite) : lista;
    }

    public EstadisticasGeneralesDTO estadisticasGenerales() {
        String cancionTop = cancionRepo.cancionMasReproducida();
        String artistaTop = artistaRepo.artistaMasCanciones();

        List<Object[]> proms = cancionRepo.promedioDuracionPorGenero();
        List<PromedioGeneroDTO> promsDTO = new ArrayList<>();
        for (Object[] row : proms) {
            promsDTO.add(new PromedioGeneroDTO((String) row[0], row[1] != null ? ((Number) row[1]).doubleValue() : 0d));
        }

        List<Object[]> porPais = cancionRepo.totalReproduccionesPorPais();
        List<PaisReproduccionesDTO> paisDTO = new ArrayList<>();
        for (Object[] row : porPais) {
            paisDTO.add(new PaisReproduccionesDTO((String) row[0], row[1] != null ? ((Number) row[1]).longValue() : 0L));
        }

        return new EstadisticasGeneralesDTO(cancionTop, artistaTop, promsDTO, paisDTO);
    }

    public Map<String, List<CancionReporteDTO>> reportePorTodosLosGeneros() {
        List<String> generos = artistaRepo.obtenerGeneros();
        Map<String, List<CancionReporteDTO>> reporte = new LinkedHashMap<>();

        for (String genero : generos) {
            List<CancionReporteDTO> canciones = cancionRepo.cancionesPorGenero(genero);
            reporte.put(genero, canciones);
        }
        return reporte;
    }
}
