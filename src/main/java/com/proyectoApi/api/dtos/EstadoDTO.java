package com.proyectoApi.api.dtos;

import com.proyectoApi.api.entity.Estado;

public class EstadoDTO {
    private Integer estadoId;
    private String nombre;

    // Constructor de mapeo de Entidad a DTO
    public EstadoDTO(Estado estado) {
        this.estadoId = estado.getEstadoId();
        this.nombre = estado.getNombre();
    }

    // Getters (necesarios para serialización JSON)
    public Integer getEstadoId() { return estadoId; }
    public String getNombre() { return nombre; }
}