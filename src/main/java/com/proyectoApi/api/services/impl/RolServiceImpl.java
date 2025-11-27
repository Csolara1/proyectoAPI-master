package com.proyectoApi.api.services.impl;

import com.proyectoApi.api.entity.Rol;
import com.proyectoApi.api.repositories.RolRepository; 
import com.proyectoApi.api.services.RolService;       
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RolServiceImpl implements RolService {

    @Autowired
    private RolRepository rolRepository;

    @Override
    public List<Rol> findAll() {
        return rolRepository.findAll();
    }

    // 1. CREAR ROL (POST)
    @Override
    public Rol save(Rol rol) {
        return rolRepository.save(rol);
    }

    // 2. MODIFICAR ROL (PUT)
    @Override
    public Rol update(Integer id, Rol rolDetalles) {
        // findById ahora busca un Integer
        Optional<Rol> rolExistente = rolRepository.findById(id); 

        if (rolExistente.isPresent()) {
            Rol rol = rolExistente.get();
            
            if (rolDetalles.getNombre() != null) {
                rol.setNombre(rolDetalles.getNombre());
            }
            
            return rolRepository.save(rol);
        } else {
            return null;
        }
    }

    // 3. ELIMINAR ROL (DELETE)
    @Override
    public void deleteById(Integer id) { 
        // deleteById ahora usa Integer
        rolRepository.deleteById(id);
    }
}