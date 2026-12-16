package com.project.app_agile_management.application.dto.back;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CustomerDto {
    private Long id;
    private String nombre;
    private String correo;
    private String telefono;
    private String rol;
    private Boolean isHabilitado;
}
