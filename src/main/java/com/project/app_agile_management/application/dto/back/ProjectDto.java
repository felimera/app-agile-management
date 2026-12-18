package com.project.app_agile_management.application.dto.back;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class ProjectDto {
    private Long id;
    private String nombre;
    private String contrasena;
    private String tipoMetodologia;
    private String descripcion;
    private LocalDate fechaInicio;
}
