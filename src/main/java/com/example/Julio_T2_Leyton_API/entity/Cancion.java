package com.example.Julio_T2_Leyton_API.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "canciones")
public class Cancion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_cancion;

    @Column(name = "titulo", nullable = false, length = 150)
    private String titulo;

    @Column(name = "duracion_segundos")
    private Integer duracion_segundos;

    @Column(name = "fecha_lanzamiento")
    private LocalDate fecha_lanzamiento;

    @Column(name = "numero_reproducciones")
    private Integer numero_reproducciones;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_artista")
    private Artista artista;

    public Cancion() {}

    public Cancion(Integer id_cancion, String titulo, Integer duracion_segundos, LocalDate fecha_lanzamiento,
                   Integer numero_reproducciones, Artista artista) {
        this.id_cancion = id_cancion;
        this.titulo = titulo;
        this.duracion_segundos = duracion_segundos;
        this.fecha_lanzamiento = fecha_lanzamiento;
        this.numero_reproducciones = numero_reproducciones;
        this.artista = artista;
    }

    public Integer getId_cancion() { return id_cancion; }
    public void setId_cancion(Integer id_cancion) { this.id_cancion = id_cancion; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public Integer getDuracion_segundos() { return duracion_segundos; }
    public void setDuracion_segundos(Integer duracion_segundos) { this.duracion_segundos = duracion_segundos; }

    public LocalDate getFecha_lanzamiento() { return fecha_lanzamiento; }
    public void setFecha_lanzamiento(LocalDate fecha_lanzamiento) { this.fecha_lanzamiento = fecha_lanzamiento; }

    public Integer getNumero_reproducciones() { return numero_reproducciones; }
    public void setNumero_reproducciones(Integer numero_reproducciones) { this.numero_reproducciones = numero_reproducciones; }

    public Artista getArtista() { return artista; }
    public void setArtista(Artista artista) { this.artista = artista; }
}
