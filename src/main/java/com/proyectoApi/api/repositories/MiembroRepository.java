package com.proyectoApi.api.repositories;

import com.proyectoApi.api.entity.Miembro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MiembroRepository extends JpaRepository<Miembro, Long> {
    // Ejemplo de método personalizado que Spring implementa:
    Optional<Miembro> findByEmail(String email);
}