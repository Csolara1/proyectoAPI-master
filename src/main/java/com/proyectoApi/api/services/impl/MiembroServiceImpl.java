package com.proyectoApi.api.services.impl;

import com.proyectoApi.api.entity.Miembro;
import com.proyectoApi.api.repositories.MiembroRepository;
import com.proyectoApi.api.services.MiembroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MiembroServiceImpl implements MiembroService {

    @Autowired
    private MiembroRepository miembroRepository;

    @Override
    public List<Miembro> findAll() {
        return miembroRepository.findAll();
    }

    // 1. CREAR MIEMBRO (POST)
    @Override
    public Miembro save(Miembro miembro) {
        return miembroRepository.save(miembro);
    }

    // 2. MODIFICAR MIEMBRO (PUT)
    @Override
    public Miembro update(Long id, Miembro miembroDetalles) {
        Optional<Miembro> miembroExistente = miembroRepository.findById(id);

        if (miembroExistente.isPresent()) {
            Miembro miembro = miembroExistente.get();

            // --- ACTUALIZACIÓN DE CAMPOS ---
            if (miembroDetalles.getNombre() != null) {
                miembro.setNombre(miembroDetalles.getNombre());
            }
            if (miembroDetalles.getEmail() != null) {
                miembro.setEmail(miembroDetalles.getEmail());
            }

            // Manejo de la Clave Foránea: Rol
            // Asumo que tu entidad Miembro usa un Integer rolId, similar a Tarea
            if (miembroDetalles.getRolId() != null) {
                miembro.setRolId(miembroDetalles.getRolId());
            }
            // -------------------------------

            return miembroRepository.save(miembro);
        } else {
            return null; // El Controller manejará el 404
        }
    }

    // 3. ELIMINAR MIEMBRO (DELETE)
    @Override
    public void deleteById(Long id) {
        miembroRepository.deleteById(id);
    }

    @Override
    public Miembro findByEmail(String email) {
        // Usamos .orElse(null) para devolver null si no lo encuentra
        return miembroRepository.findByEmail(email).orElse(null);
    }
}