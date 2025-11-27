package com.proyectoApi.api.dtos;

import com.proyectoApi.api.entity.Proyecto;
import java.time.LocalDate;

public class ProyectoDTO {
    private Long proyectoId;
    private String nombre;
    private String descripcion;
    private LocalDate fechaInicio;
    private LocalDate fechaFinEstimada;
    private Integer liderId;
    // Opcional: private String nombreLider; (Si usáramos un constructor de datos crudos con JOIN)

    // Constructor de mapeo de Entidad a DTO
    public ProyectoDTO(Proyecto proyecto) {
        this.proyectoId = proyecto.getProyectoId();
        this.nombre = proyecto.getNombre();
        this.descripcion = proyecto.getDescripcion();
        this.fechaInicio = proyecto.getFechaInicio();
        this.fechaFinEstimada = proyecto.getFechaFinEstimada();
        this.liderId = proyecto.getLiderId();
    }

    // Getters
    public Long getProyectoId() { return proyectoId; }
    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }
    public LocalDate getFechaInicio() { return fechaInicio; }
    public LocalDate getFechaFinEstimada() { return fechaFinEstimada; }
    public Integer getLiderId() { return liderId; }
}