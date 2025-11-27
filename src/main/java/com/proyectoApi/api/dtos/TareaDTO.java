package com.proyectoApi.api.dtos;

import com.proyectoApi.api.entity.Tarea;
import java.time.LocalDate;

public class TareaDTO {
    private Long tareaId;
    private Long proyectoId;
    private String titulo;
    private String descripcion;
    private LocalDate fechaVencimiento;
    private Integer estadoId;
    private Integer asignadoA;
    // Opcional: private String nombreEstado; private String nombreAsignado;

    // Constructor de mapeo de Entidad a DTO
    public TareaDTO(Tarea tarea) {
        this.tareaId = tarea.getTareaId();
        this.proyectoId = tarea.getProyectoId();
        this.titulo = tarea.getTitulo();
        this.descripcion = tarea.getDescripcion();
        this.fechaVencimiento = tarea.getFechaVencimiento();
        this.estadoId = tarea.getEstadoId();
        this.asignadoA = tarea.getAsignadoA();
    }

    // Getters
    public Long getTareaId() { return tareaId; }
    public Long getProyectoId() { return proyectoId; }
    public String getTitulo() { return titulo; }
    public String getDescripcion() { return descripcion; }
    public LocalDate getFechaVencimiento() { return fechaVencimiento; }
    public Integer getEstadoId() { return estadoId; }
    public Integer getAsignadoA() { return asignadoA; }
}