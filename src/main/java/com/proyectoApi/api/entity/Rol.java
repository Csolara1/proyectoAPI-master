package com.proyectoApi.api.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "roles") // Mapea a la tabla 'roles' de PostgreSQL
public class Rol {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "rol_id")
    private Integer rolId; // Mapeo de snake_case a camelCase

    private String nombre;

    // --- Constructor Vacío (Obligatorio para JPA) ---
    public Rol() {}

    // --- Getters y Setters (Obligatorios para JPA) ---
    public Integer getRolId() {
        return rolId;
    }

    public void setRolId(Integer rolId) {
        this.rolId = rolId;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}