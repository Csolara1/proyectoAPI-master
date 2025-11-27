package com.proyectoApi.api.repositories;

import com.proyectoApi.api.entity.Proyecto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProyectoRepository extends JpaRepository<Proyecto, Long> {
    // Aquí iría un método para buscar proyectos por líder, por ejemplo:
    // List<Proyecto> findByLiderId(Integer liderId);
}