package com.proyectoApi.api.services;

import com.proyectoApi.api.entity.Estado;
import java.util.List;

public interface EstadoService {

    List<Estado> findAll();
    
    Estado save(Estado estado);
    // Cambiamos Long a Integer
    Estado update(Integer id, Estado estadoDetalles); 
    void deleteById(Integer id); // Cambiamos Long a Integer
}