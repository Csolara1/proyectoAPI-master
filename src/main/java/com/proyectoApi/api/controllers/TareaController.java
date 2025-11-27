package com.proyectoApi.api.controllers; 
// Si no tienes el paquete 'controller', usa: package com.proyectoApi.api;

import com.proyectoApi.api.entity.Tarea;
import com.proyectoApi.api.services.TareaService; // Importar desde services
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity; 
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tareas")
public class TareaController {

    @Autowired
    private TareaService tareaService;

    // GET: Listar todas (Endpoint de ejemplo)
    @GetMapping
    public ResponseEntity<List<Tarea>> listarTodasLasTareas() {
        return new ResponseEntity<>(tareaService.findAll(), HttpStatus.OK);
    }

    // 1. CREAR TAREA (POST)
    @PostMapping
    public ResponseEntity<Tarea> crearTarea(@RequestBody Tarea tarea) {
        Tarea nuevaTarea = tareaService.save(tarea);
        return new ResponseEntity<>(nuevaTarea, HttpStatus.CREATED); 
    }

    // 2. MODIFICAR TAREA (PUT)
    @PutMapping("/{id}")
    public ResponseEntity<Tarea> actualizarTarea(@PathVariable Long id, @RequestBody Tarea tareaDetalles) {
        Tarea tareaActualizada = tareaService.update(id, tareaDetalles);
        
        if (tareaActualizada == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND); 
        }
        return new ResponseEntity<>(tareaActualizada, HttpStatus.OK);
    }

    // 3. ELIMINAR TAREA (DELETE)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarTarea(@PathVariable Long id) {
        tareaService.deleteById(id); 
        return new ResponseEntity<>(HttpStatus.NO_CONTENT); 
    }
}