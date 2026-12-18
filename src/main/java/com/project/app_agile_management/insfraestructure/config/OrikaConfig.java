package com.project.app_agile_management.insfraestructure.config;

import com.project.app_agile_management.application.dto.back.CustomerDto;
import com.project.app_agile_management.application.dto.back.ProjectDto;
import com.project.app_agile_management.domain.models.Customer;
import com.project.app_agile_management.domain.models.Project;
import ma.glasnost.orika.MapperFacade;
import ma.glasnost.orika.MapperFactory;
import ma.glasnost.orika.impl.DefaultMapperFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OrikaConfig {

    @Bean
    public MapperFacade mapperFacade() {
        MapperFactory mapperFactory = new DefaultMapperFactory.Builder().build();

        builderToProject(mapperFactory);
        builderToCustomer(mapperFactory);

        return mapperFactory.getMapperFacade();
    }

    private static void builderToProject(MapperFactory mapperFactory) {
        mapperFactory.classMap(ProjectDto.class, Project.class)
                .field("nombre", "name")
                .field("contrasena", "passwordProject")
                .field("tipoMetodologia", "typeMethodology")
                .field("descripcion", "description")
                .field("fechaInicio", "starDate")
                .byDefault()
                .register();
    }

    private static void builderToCustomer(MapperFactory mapperFactory) {
        mapperFactory.classMap(CustomerDto.class, Customer.class)
                .field("nombre", "name")
                .field("correo", "email")
                .field("telefono", "phone")
                .field("isHabilitado", "isEnable")
                .byDefault()
                .register();
    }
}
