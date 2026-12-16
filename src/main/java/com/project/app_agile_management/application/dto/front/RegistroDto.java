package com.project.app_agile_management.application.dto.front;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegistroDto {
    private String nombre;
    private String correo;
    private String telefono;
    private String contrasena;
    private String verificarContrasena;
}
