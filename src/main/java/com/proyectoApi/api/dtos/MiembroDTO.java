package com.proyectoApi.api.dtos;

import com.proyectoApi.api.entity.Miembro;
import java.time.LocalDateTime;

public class MiembroDTO {
    private Long miembroId;
    private String email;
    private String nombre;
    private LocalDateTime fechaRegistro;
    private Integer rolId;
    // NOTA: Se omite la contrasenaHash

    // Constructor de mapeo de Entidad a DTO
    public MiembroDTO(Miembro miembro) {
        this.miembroId = miembro.getMiembroId();
        this.email = miembro.getEmail();
        this.nombre = miembro.getNombre();
        this.fechaRegistro = miembro.getFechaRegistro();
        this.rolId = miembro.getRolId();
    }

    // Getters
    public Long getMiembroId() { return miembroId; }
    public String getEmail() { return email; }
    public String getNombre() { return nombre; }
    public LocalDateTime getFechaRegistro() { return fechaRegistro; }
    public Integer getRolId() { return rolId; }
}