package com.example.Julio_T2_Leyton_API.dto;

public class PromedioGeneroDTO {
    private String genero;
    private Double promedio_duracion_seg;

    public PromedioGeneroDTO(String genero, Double promedio_duracion_seg) {
        this.genero = genero;
        this.promedio_duracion_seg = promedio_duracion_seg;
    }

    public String getGenero() { return genero; }
    public Double getPromedio_duracion_seg() { return promedio_duracion_seg; }
}
