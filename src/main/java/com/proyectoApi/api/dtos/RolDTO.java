package com.proyectoApi.api.dtos;

import com.proyectoApi.api.entity.Rol;

public class RolDTO {
    private Integer rolId;
    private String nombre;

    /**
     * Constructor de mapeo:
     * Convierte la Entidad (Rol) a este DTO.
     */
    public RolDTO(Rol rol) {
        this.rolId = rol.getRolId();
        this.nombre = rol.getNombre();
    }

    // --- Getters (Necesarios para que Spring los serialice a JSON) ---
    public Integer getRolId() {
        return rolId;
    }

    public String getNombre() {
        return nombre;
    }
}