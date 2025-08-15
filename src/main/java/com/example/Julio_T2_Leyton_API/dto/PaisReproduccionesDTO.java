package com.example.Julio_T2_Leyton_API.dto;

public class PaisReproduccionesDTO {
    private String pais;
    private Long total_reproducciones;

    public PaisReproduccionesDTO(String pais, Long total_reproducciones) {
        this.pais = pais;
        this.total_reproducciones = total_reproducciones;
    }

    public String getPais() { return pais; }
    public Long getTotal_reproducciones() { return total_reproducciones; }
}
