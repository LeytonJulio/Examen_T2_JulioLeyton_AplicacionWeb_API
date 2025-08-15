package com.example.Julio_T2_Leyton_API.service;

import com.example.Julio_T2_Leyton_API.entity.Cancion;
import com.example.Julio_T2_Leyton_API.repository.CancionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CancionService {

    private final CancionRepository repo;

    public CancionService(CancionRepository repo) {
        this.repo = repo;
    }
    public Cancion actualizar(Integer id, Cancion c) {
        if (!repo.existsById(id)) throw new RuntimeException("Canción no encontrada");
        c.setId_cancion(id);
        return repo.save(c);
    }



    public List<Cancion> listar() { return repo.findAll(); }

    public Optional<Cancion> obtener(Integer id) { return repo.findById(id); }

    public Cancion crear(Cancion c) {
        Integer idArtista = (c.getArtista() != null) ? c.getArtista().getId_artista() : null;
        if (idArtista == null) throw new RuntimeException("Debe indicar artista");
        if (repo.existsTituloByArtista(c.getTitulo(), idArtista))
            throw new RuntimeException("Canción duplicada para este artista");
        return repo.save(c);
    }

    public void eliminar(Integer id) { repo.deleteById(id); }
}
