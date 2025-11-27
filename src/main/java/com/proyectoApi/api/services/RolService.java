package com.proyectoApi.api.services;

import com.proyectoApi.api.entity.Rol;
import java.util.List;

public interface RolService {

    List<Rol> findAll();
    
    Rol save(Rol rol);
    // Cambiamos a Integer
    Rol update(Integer id, Rol rolDetalles); 
    void deleteById(Integer id); // Cambiamos a Integer
}