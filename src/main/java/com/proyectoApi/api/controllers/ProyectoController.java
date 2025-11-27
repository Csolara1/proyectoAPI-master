package com.proyectoApi.api.controllers;

import com.proyectoApi.api.entity.Proyecto;
import com.proyectoApi.api.services.ProyectoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/proyectos")
public class ProyectoController {

    @Autowired
    private ProyectoService proyectoService;

    // GET: Listar todos (Endpoint de ejemplo)
    @GetMapping
    public ResponseEntity<List<Proyecto>> listarTodosLosProyectos() {
        return new ResponseEntity<>(proyectoService.findAll(), HttpStatus.OK);
    }
    
    // 1. CREAR PROYECTO (POST: /api/proyectos)
    @PostMapping
    public ResponseEntity<Proyecto> crearProyecto(@RequestBody Proyecto proyecto) {
        Proyecto nuevoProyecto = proyectoService.save(proyecto);
        return new ResponseEntity<>(nuevoProyecto, HttpStatus.CREATED); 
    }

    // 2. MODIFICAR PROYECTO (PUT: /api/proyectos/{id})
    @PutMapping("/{id}")
    public ResponseEntity<Proyecto> actualizarProyecto(@PathVariable Long id, @RequestBody Proyecto proyectoDetalles) {
        Proyecto proyectoActualizado = proyectoService.update(id, proyectoDetalles);
        
        if (proyectoActualizado == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND); // 404
        }
        return new ResponseEntity<>(proyectoActualizado, HttpStatus.OK);
    }

    // 3. ELIMINAR PROYECTO (DELETE: /api/proyectos/{id})
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarProyecto(@PathVariable Long id) {
        proyectoService.deleteById(id); 
        return new ResponseEntity<>(HttpStatus.NO_CONTENT); // 204
    }
}