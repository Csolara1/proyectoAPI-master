package com.proyectoApi.api.services.impl;

import com.proyectoApi.api.entity.Estado;
import com.proyectoApi.api.repositories.EstadoRepository; 
import com.proyectoApi.api.services.EstadoService;       
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EstadoServiceImpl implements EstadoService {

    @Autowired
    private EstadoRepository estadoRepository;

    @Override
    public List<Estado> findAll() {
        return estadoRepository.findAll();
    }

    @Override
    public Estado save(Estado estado) {
        return estadoRepository.save(estado);
    }

    // UPDATE - Usamos Integer para el ID
    @Override
    public Estado update(Integer id, Estado estadoDetalles) {
        Optional<Estado> estadoExistente = estadoRepository.findById(id); 

        if (estadoExistente.isPresent()) {
            Estado estado = estadoExistente.get();
            
            if (estadoDetalles.getNombre() != null) {
                estado.setNombre(estadoDetalles.getNombre());
            }
            
            return estadoRepository.save(estado);
        } else {
            return null;
        }
    }

    // DELETE - Usamos Integer para el ID
    @Override
    public void deleteById(Integer id) { 
        estadoRepository.deleteById(id);
    }
}