package com.example.Julio_T2_Leyton_API.dto;

import java.time.LocalDate;

public class CancionReporteDTO {
    private String titulo;
    private Integer duracion_segundos;
    private LocalDate fecha_lanzamiento;
    private Integer numero_reproducciones;
    private String nombre_artista;
    private String pais_origen;
    private String genero_musical;

    public CancionReporteDTO(String titulo, Integer duracion_segundos, LocalDate fecha_lanzamiento,
                             Integer numero_reproducciones, String nombre_artista,
                             String pais_origen, String genero_musical) {
        this.titulo = titulo;
        this.duracion_segundos = duracion_segundos;
        this.fecha_lanzamiento = fecha_lanzamiento;
        this.numero_reproducciones = numero_reproducciones;
        this.nombre_artista = nombre_artista;
        this.pais_origen = pais_origen;
        this.genero_musical = genero_musical;
    }

    public String getTitulo() { return titulo; }
    public Integer getDuracion_segundos() { return duracion_segundos; }
    public LocalDate getFecha_lanzamiento() { return fecha_lanzamiento; }
    public Integer getNumero_reproducciones() { return numero_reproducciones; }
    public String getNombre_artista() { return nombre_artista; }
    public String getPais_origen() { return pais_origen; }
    public String getGenero_musical() { return genero_musical; }
}
