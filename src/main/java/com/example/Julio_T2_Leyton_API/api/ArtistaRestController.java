package com.example.Julio_T2_Leyton_API.api;

import com.example.Julio_T2_Leyton_API.entity.Artista;
import com.example.Julio_T2_Leyton_API.service.ArtistaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/artistas")
@CrossOrigin(origins = "*")
public class ArtistaRestController {

    private final ArtistaService service;

    public ArtistaRestController(ArtistaService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Artista>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Artista> obtener(@PathVariable Integer id) {
        return service.obtener(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Artista> crear(@RequestBody Artista artista) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(artista));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Artista> actualizar(@PathVariable Integer id, @RequestBody Artista artista) {
        return ResponseEntity.ok(service.actualizar(id, artista));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
