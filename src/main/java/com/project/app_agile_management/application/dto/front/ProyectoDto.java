package com.project.app_agile_management.application.dto.front;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class ProyectoDto {
    private String nombre;
    private String contrasena;
    private String tipoMetodologia;
    private String descripcion;
    private LocalDate fechaInicio;
}
