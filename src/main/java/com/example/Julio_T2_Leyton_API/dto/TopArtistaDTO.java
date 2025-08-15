package com.example.Julio_T2_Leyton_API.dto;

public class TopArtistaDTO {
    private String nombre_artista;
    private Long total_reproducciones;

    public TopArtistaDTO(String nombre_artista, Long total_reproducciones) {
        this.nombre_artista = nombre_artista;
        this.total_reproducciones = total_reproducciones;
    }

    public String getNombre_artista() { return nombre_artista; }
    public Long getTotal_reproducciones() { return total_reproducciones; }
}
