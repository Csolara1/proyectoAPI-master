package com.proyectoApi.api.repositories;

import com.proyectoApi.api.entity.Estado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
// JpaRepository<Entidad, Tipo_del_ID>
public interface EstadoRepository extends JpaRepository<Estado, Integer> {
    // Spring crea automáticamente todos los métodos CRUD (findAll, save, etc.)
}