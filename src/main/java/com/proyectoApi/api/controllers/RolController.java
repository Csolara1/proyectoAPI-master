package com.proyectoApi.api.controllers;

import com.proyectoApi.api.entity.Rol;
import com.proyectoApi.api.services.RolService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/roles")
public class RolController {

    @Autowired
    private RolService rolService;

    // GET: Listar todos (Endpoint de ejemplo)
    @GetMapping
    public ResponseEntity<List<Rol>> listarTodosLosRoles() {
        return new ResponseEntity<>(rolService.findAll(), HttpStatus.OK);
    }
    
    // 1. CREAR ROL (POST: /api/roles)
    @PostMapping
    public ResponseEntity<Rol> crearRol(@RequestBody Rol rol) {
        Rol nuevoRol = rolService.save(rol);
        return new ResponseEntity<>(nuevoRol, HttpStatus.CREATED); 
    }

    // 2. MODIFICAR ROL (PUT)
    @PutMapping("/{id}")
    public ResponseEntity<Rol> actualizarRol(@PathVariable Long id, @RequestBody Rol rolDetalles) {
        // Convertimos Long a Integer
        Rol rolActualizado = rolService.update(id.intValue(), rolDetalles);
        
        if (rolActualizado == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND); 
        }
        return new ResponseEntity<>(rolActualizado, HttpStatus.OK);
    }

    // 3. ELIMINAR ROL (DELETE)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarRol(@PathVariable Long id) {
        // Convertimos Long a Integer
        rolService.deleteById(id.intValue()); 
        return new ResponseEntity<>(HttpStatus.NO_CONTENT); 
    }
}