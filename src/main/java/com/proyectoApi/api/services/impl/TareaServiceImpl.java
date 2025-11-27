package com.proyectoApi.api.services.impl;

import com.proyectoApi.api.entity.Tarea;
import com.proyectoApi.api.repositories.TareaRepository;
import com.proyectoApi.api.services.TareaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TareaServiceImpl implements TareaService {

    @Autowired
    private TareaRepository tareaRepository;

    @Override
    public List<Tarea> findAll() {
        return tareaRepository.findAll();
    }

    @Override
    public Tarea save(Tarea tarea) {
        return tareaRepository.save(tarea);
    }

    @Override
    public Tarea findById(Long id) {
        return tareaRepository.findById(id).orElse(null);
    }

    // MÉTODO UPDATE CORREGIDO
    @Override
    public Tarea update(Long id, Tarea tareaDetalles) {
        Optional<Tarea> tareaExistente = tareaRepository.findById(id);

        if (tareaExistente.isPresent()) {
            Tarea tarea = tareaExistente.get();

            // --- ACTUALIZACIÓN DE CAMPOS PRIMARIOS ---
            if (tareaDetalles.getTitulo() != null) {
                tarea.setTitulo(tareaDetalles.getTitulo());
            }
            if (tareaDetalles.getDescripcion() != null) {
                tarea.setDescripcion(tareaDetalles.getDescripcion());
            }
            // Agregamos la fecha de vencimiento
            if (tareaDetalles.getFechaVencimiento() != null) {
                tarea.setFechaVencimiento(tareaDetalles.getFechaVencimiento());
            }

            // --- MANEJO SEGURO DE CLAVES FORÁNEAS (IDs) ---

            // 1. Manejo de Estado (usando Integer estadoId)
            if (tareaDetalles.getEstadoId() != null) {
                tarea.setEstadoId(tareaDetalles.getEstadoId());
            }

            // 2. Manejo de Proyecto (usando Long proyectoId)
            if (tareaDetalles.getProyectoId() != null) {
                tarea.setProyectoId(tareaDetalles.getProyectoId());
            }

            // 3. Manejo de Miembro Asignado (usando Integer asignadoA)
            if (tareaDetalles.getAsignadoA() != null) {
                tarea.setAsignadoA(tareaDetalles.getAsignadoA());
            }
            // --- FIN DEL MANEJO DE RELACIONES ---

            return tareaRepository.save(tarea);
        } else {
            return null;
        }
    }

    @Override
    public void deleteById(Long id) {
        tareaRepository.deleteById(id);
    }
}