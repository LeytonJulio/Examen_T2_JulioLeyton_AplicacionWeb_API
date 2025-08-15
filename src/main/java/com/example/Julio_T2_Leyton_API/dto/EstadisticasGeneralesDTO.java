package com.example.Julio_T2_Leyton_API.dto;

import java.util.List;

public class EstadisticasGeneralesDTO {
    private String cancion_mas_reproducida;
    private String artista_mas_canciones;
    private List<PromedioGeneroDTO> promedio_duracion_por_genero;
    private List<PaisReproduccionesDTO> total_reproducciones_por_pais;

    public EstadisticasGeneralesDTO(String cancion_mas_reproducida,
                                    String artista_mas_canciones,
                                    List<PromedioGeneroDTO> promedio_duracion_por_genero,
                                    List<PaisReproduccionesDTO> total_reproducciones_por_pais) {
        this.cancion_mas_reproducida = cancion_mas_reproducida;
        this.artista_mas_canciones = artista_mas_canciones;
        this.promedio_duracion_por_genero = promedio_duracion_por_genero;
        this.total_reproducciones_por_pais = total_reproducciones_por_pais;
    }

    public String getCancion_mas_reproducida() { return cancion_mas_reproducida; }
    public String getArtista_mas_canciones() { return artista_mas_canciones; }
    public List<PromedioGeneroDTO> getPromedio_duracion_por_genero() { return promedio_duracion_por_genero; }
    public List<PaisReproduccionesDTO> getTotal_reproducciones_por_pais() { return total_reproducciones_por_pais; }
}
