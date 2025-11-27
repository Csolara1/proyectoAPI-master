package com.proyectoApi.api.services;

import com.proyectoApi.api.entity.Tarea;

import java.util.List;

public interface TareaService {

    List<Tarea> findAll();
    
    // Métodos CRUD
    Tarea save(Tarea tarea);
    Tarea update(Long id, Tarea tareaDetalles);
    void deleteById(Long id);
    Tarea findById(Long id);
}