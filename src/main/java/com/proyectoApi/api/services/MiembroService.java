package com.proyectoApi.api.services;

import com.proyectoApi.api.entity.Miembro;
import java.util.List;

public interface MiembroService {

    List<Miembro> findAll();
    
    // Métodos CRUD
    Miembro save(Miembro miembro);
    Miembro update(Long id, Miembro miembroDetalles);
    void deleteById(Long id);
    Miembro findByEmail(String email);
}