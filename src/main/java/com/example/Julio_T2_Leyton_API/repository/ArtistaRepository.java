package com.example.Julio_T2_Leyton_API.repository;

import com.example.Julio_T2_Leyton_API.entity.Artista;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;


import java.util.List;


@Repository
public interface ArtistaRepository extends JpaRepository<Artista, Integer> {

    // Artista con más canciones
    @Query("SELECT a.nombre_artista FROM Artista a WHERE size(a.canciones) = (" +
            "SELECT MAX(size(ar.canciones)) FROM Artista ar)")
    String artistaMasCanciones();

    @Query("SELECT DISTINCT a.genero_musical FROM Artista a")
    List<String> obtenerGeneros();






}
