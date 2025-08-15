package com.example.Julio_T2_Leyton_API.repository;

import com.example.Julio_T2_Leyton_API.dto.CancionReporteDTO;
import com.example.Julio_T2_Leyton_API.dto.TopArtistaDTO;
import com.example.Julio_T2_Leyton_API.entity.Cancion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CancionRepository extends JpaRepository<Cancion, Integer> {

    // Evitar canción duplicada por artista (uso @Query para no depender del nombre del campo id_artista)
    @Query("SELECT COUNT(c) > 0 FROM Cancion c WHERE c.titulo = :titulo AND c.artista.id_artista = :idArtista")
    boolean existsTituloByArtista(String titulo, Integer idArtista);

    // Parte A: canciones por género (del artista)
    @Query("SELECT new com.example.Julio_T2_Leyton_API.dto.CancionReporteDTO(" +
            "c.titulo, c.duracion_segundos, c.fecha_lanzamiento, c.numero_reproducciones, " +
            "a.nombre_artista, a.pais_origen, a.genero_musical) " +
            "FROM Cancion c JOIN c.artista a WHERE a.genero_musical = :genero")
    List<CancionReporteDTO> cancionesPorGenero(String genero);

    // Parte B (1): canción más reproducida (título)
    @Query("SELECT c.titulo FROM Cancion c WHERE c.numero_reproducciones = (" +
            "SELECT MAX(c2.numero_reproducciones) FROM Cancion c2)")
    String cancionMasReproducida();

    // Parte B (3): promedio de duración por género
    @Query("SELECT a.genero_musical, AVG(c.duracion_segundos) " +
            "FROM Cancion c JOIN c.artista a GROUP BY a.genero_musical")
    List<Object[]> promedioDuracionPorGenero();

    // Parte B (4): total de reproducciones por país
    @Query("SELECT a.pais_origen, SUM(c.numero_reproducciones) " +
            "FROM Cancion c JOIN c.artista a GROUP BY a.pais_origen")
    List<Object[]> totalReproduccionesPorPais();

    // Parte C: Top artistas por reproducciones
    @Query("SELECT new com.example.Julio_T2_Leyton_API.dto.TopArtistaDTO(a.nombre_artista, SUM(c.numero_reproducciones)) " +
            "FROM Cancion c JOIN c.artista a GROUP BY a.nombre_artista " +
            "ORDER BY SUM(c.numero_reproducciones) DESC")
    List<TopArtistaDTO> topArtistas();
}
