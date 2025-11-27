package com.proyectoApi.api.services;

import com.proyectoApi.api.entity.Proyecto;
import java.util.List;

public interface ProyectoService {

    List<Proyecto> findAll();
    
    // Métodos CRUD
    Proyecto save(Proyecto proyecto);
    Proyecto update(Long id, Proyecto proyectoDetalles);
    void deleteById(Long id);
}