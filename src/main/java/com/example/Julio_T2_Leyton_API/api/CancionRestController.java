package com.example.Julio_T2_Leyton_API.api;

import com.example.Julio_T2_Leyton_API.entity.Cancion;
import com.example.Julio_T2_Leyton_API.service.CancionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/canciones")
@CrossOrigin(origins = "*")
public class CancionRestController {

    private final CancionService service;

    public CancionRestController(CancionService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Cancion>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cancion> obtener(@PathVariable Integer id) {
        return service.obtener(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Cancion> crear(@RequestBody Cancion cancion) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(cancion));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
