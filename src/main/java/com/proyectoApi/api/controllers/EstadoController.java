package com.proyectoApi.api.controllers;

import com.proyectoApi.api.entity.Estado;
import com.proyectoApi.api.services.EstadoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/estados")
public class EstadoController {

    @Autowired
    private EstadoService estadoService;

    @GetMapping
    public ResponseEntity<List<Estado>> listarTodosLosEstados() {
        return new ResponseEntity<>(estadoService.findAll(), HttpStatus.OK);
    }
    
    @PostMapping
    public ResponseEntity<Estado> crearEstado(@RequestBody Estado estado) {
        Estado nuevoEstado = estadoService.save(estado);
        return new ResponseEntity<>(nuevoEstado, HttpStatus.CREATED); 
    }

    // 2. MODIFICAR ESTADO (PUT)
    @PutMapping("/{id}")
    public ResponseEntity<Estado> actualizarEstado(@PathVariable Long id, @RequestBody Estado estadoDetalles) {
        // Convertimos el Long del PathVariable a Integer para el servicio
        Estado estadoActualizado = estadoService.update(id.intValue(), estadoDetalles);
        
        if (estadoActualizado == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND); 
        }
        return new ResponseEntity<>(estadoActualizado, HttpStatus.OK);
    }

    // 3. ELIMINAR ESTADO (DELETE)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarEstado(@PathVariable Long id) {
        // Convertimos el Long del PathVariable a Integer para el servicio
        estadoService.deleteById(id.intValue()); 
        return new ResponseEntity<>(HttpStatus.NO_CONTENT); 
    }
}