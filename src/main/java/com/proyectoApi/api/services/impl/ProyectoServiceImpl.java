package com.proyectoApi.api.services.impl;

import com.proyectoApi.api.entity.Proyecto;
import com.proyectoApi.api.repositories.ProyectoRepository; 
import com.proyectoApi.api.services.ProyectoService;       
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProyectoServiceImpl implements ProyectoService {

    @Autowired
    private ProyectoRepository proyectoRepository;

    @Override
    public List<Proyecto> findAll() {
        return proyectoRepository.findAll();
    }

    // 1. CREAR PROYECTO (POST)
    @Override
    public Proyecto save(Proyecto proyecto) {
        return proyectoRepository.save(proyecto);
    }

    // 2. MODIFICAR PROYECTO (PUT)
    @Override
    public Proyecto update(Long id, Proyecto proyectoDetalles) {
        Optional<Proyecto> proyectoExistente = proyectoRepository.findById(id);

        if (proyectoExistente.isPresent()) {
            Proyecto proyecto = proyectoExistente.get();
            
            // --- ACTUALIZACIÓN DE CAMPOS PRIMARIOS ---
            if (proyectoDetalles.getNombre() != null) {
                proyecto.setNombre(proyectoDetalles.getNombre());
            }
            if (proyectoDetalles.getDescripcion() != null) {
                proyecto.setDescripcion(proyectoDetalles.getDescripcion());
            }
            
            // --- MANEJO DE CLAVE FORÁNEA (Líder/Jefe de Proyecto) ---
            // Asumo que tienes un getLiderId() o un campo similar en tu entidad Proyecto.java
            if (proyectoDetalles.getLiderId() != null) { 
                proyecto.setLiderId(proyectoDetalles.getLiderId());
            }
            // ---------------------------------------------------------
            
            return proyectoRepository.save(proyecto);
        } else {
            return null; // No encontrado
        }
    }

    // 3. ELIMINAR PROYECTO (DELETE)
    @Override
    public void deleteById(Long id) {
        // Nota: Si hay tareas asignadas a este proyecto, la base de datos
        // lanzará un error de restricción de clave foránea.
        proyectoRepository.deleteById(id);
    }
}