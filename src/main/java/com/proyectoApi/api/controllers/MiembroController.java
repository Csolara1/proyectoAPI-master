package com.proyectoApi.api.controllers;

import com.proyectoApi.api.entity.Miembro;
import com.proyectoApi.api.services.MiembroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/miembros")
public class MiembroController {

    @Autowired
    private MiembroService miembroService;

    // GET: Listar todos (Endpoint de ejemplo)
    @GetMapping
    public ResponseEntity<List<Miembro>> listarTodosLosMiembros() {
        return new ResponseEntity<>(miembroService.findAll(), HttpStatus.OK);
    }
    
    // 1. CREAR MIEMBRO (POST: /api/miembros)
    @PostMapping
    public ResponseEntity<Miembro> crearMiembro(@RequestBody Miembro miembro) {
        Miembro nuevoMiembro = miembroService.save(miembro);
        return new ResponseEntity<>(nuevoMiembro, HttpStatus.CREATED); 
    }

    // 2. MODIFICAR MIEMBRO (PUT: /api/miembros/{id})
    @PutMapping("/{id}")
    public ResponseEntity<Miembro> actualizarMiembro(@PathVariable Long id, @RequestBody Miembro miembroDetalles) {
        Miembro miembroActualizado = miembroService.update(id, miembroDetalles);
        
        if (miembroActualizado == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND); 
        }
        return new ResponseEntity<>(miembroActualizado, HttpStatus.OK);
    }

    // 3. ELIMINAR MIEMBRO (DELETE: /api/miembros/{id})
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarMiembro(@PathVariable Long id) {
        miembroService.deleteById(id); 
        return new ResponseEntity<>(HttpStatus.NO_CONTENT); 
    }
}