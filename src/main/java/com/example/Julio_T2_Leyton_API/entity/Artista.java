package com.example.Julio_T2_Leyton_API.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "artistas")
public class Artista {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_artista;

    @Column(name = "nombre_artista", nullable = false, length = 100)
    private String nombre_artista;

    @Column(name = "pais_origen", length = 50)
    private String pais_origen;

    @Column(name = "genero_musical", length = 50)
    private String genero_musical;

    @Column(name = "fecha_debut")
    private LocalDate fecha_debut;

    @OneToMany(mappedBy = "artista", cascade = CascadeType.ALL, fetch = FetchType.LAZY, orphanRemoval = true)
    private List<Cancion> canciones = new ArrayList<>();

    public Artista() {}

    public Artista(Integer id_artista, String nombre_artista, String pais_origen, String genero_musical, LocalDate fecha_debut) {
        this.id_artista = id_artista;
        this.nombre_artista = nombre_artista;
        this.pais_origen = pais_origen;
        this.genero_musical = genero_musical;
        this.fecha_debut = fecha_debut;
    }

    public Integer getId_artista() { return id_artista; }
    public void setId_artista(Integer id_artista) { this.id_artista = id_artista; }

    public String getNombre_artista() { return nombre_artista; }
    public void setNombre_artista(String nombre_artista) { this.nombre_artista = nombre_artista; }

    public String getPais_origen() { return pais_origen; }
    public void setPais_origen(String pais_origen) { this.pais_origen = pais_origen; }

    public String getGenero_musical() { return genero_musical; }
    public void setGenero_musical(String genero_musical) { this.genero_musical = genero_musical; }

    public LocalDate getFecha_debut() { return fecha_debut; }
    public void setFecha_debut(LocalDate fecha_debut) { this.fecha_debut = fecha_debut; }

    public List<Cancion> getCanciones() { return canciones; }
    public void setCanciones(List<Cancion> canciones) { this.canciones = canciones; }
}
