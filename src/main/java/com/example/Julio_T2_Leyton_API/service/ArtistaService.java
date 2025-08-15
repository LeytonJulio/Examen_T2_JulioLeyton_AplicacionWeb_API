package com.example.Julio_T2_Leyton_API.service;

import com.example.Julio_T2_Leyton_API.entity.Artista;
import com.example.Julio_T2_Leyton_API.repository.ArtistaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ArtistaService {

    private final ArtistaRepository repo;

    public ArtistaService(ArtistaRepository repo) {
        this.repo = repo;
    }

    public List<Artista> listar() { return repo.findAll(); }

    public Optional<Artista> obtener(Integer id) { return repo.findById(id); }

    public Artista crear(Artista a) { return repo.save(a); }

    public Artista actualizar(Integer id, Artista a) {
        if (!repo.existsById(id)) throw new RuntimeException("Artista no encontrado");
        a.setId_artista(id);
        return repo.save(a);
    }

    public void eliminar(Integer id) { repo.deleteById(id); }
}
