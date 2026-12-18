package com.project.app_agile_management.insfraestructure.controller.front;

import com.project.app_agile_management.application.dto.back.ProjectDto;
import com.project.app_agile_management.application.dto.front.ProyectoDto;
import com.project.app_agile_management.domain.models.Customer;
import com.project.app_agile_management.domain.models.catalog.TypeRol;
import com.project.app_agile_management.domain.service.IMemberProjectService;
import com.project.app_agile_management.domain.service.IProjectService;
import com.project.app_agile_management.domain.service.ISecurityService;
import com.project.app_agile_management.domain.service.ITypeRolService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.select.Select;
import com.vaadin.flow.component.textfield.PasswordField;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.binder.ValidationException;
import com.vaadin.flow.router.Route;
import jakarta.annotation.security.PermitAll;
import org.springframework.beans.factory.annotation.Autowired;

@Route(value = "Proyectos", layout = MainLayout.class)
@PermitAll
public class ProjectsView extends VerticalLayout {
    private final transient IProjectService iProjectService;
    private final transient IMemberProjectService iMemberProjectService;
    private final transient ITypeRolService iTypeRolService;
    private final transient ISecurityService iSecurityService;


    // 1. Definir los campos del formulario
    private final TextField nombre = new TextField("Nombre del proyecto");
    private final PasswordField contrasena = new PasswordField("Contraseña");
    private final Select<String> tipoMetodologia = new Select<>("Tipo de metodología");

    private final TextArea descripcion = new TextArea("Descripción");
    private final DatePicker fechaInicio = new DatePicker("Fecha de inicio del proyecto");

    // 2. Crear el Binder para enlazar con tu DTO o Entidad
    private final Binder<ProyectoDto> binder = new Binder<>(ProyectoDto.class);

    @Autowired
    public ProjectsView(IProjectService iProjectService, IMemberProjectService iMemberProjectService, ITypeRolService iTypeRolService, ISecurityService iSecurityService) {
        this.iProjectService = iProjectService;
        this.iMemberProjectService = iMemberProjectService;
        this.iTypeRolService = iTypeRolService;
        this.iSecurityService = iSecurityService;

        H3 titulo = new H3("Nuevo Proyecto");

        contrasena.setPlaceholder("Ingresa tu contraseña");
        contrasena.setRevealButtonVisible(true);

        tipoMetodologia.setItems("SCRUM", "KANBAN", "HIBRIDO");
        tipoMetodologia.setValue("HIBRIDO");

        // 3. Organizar los campos en FormLayout (se adapta solo a pantallas grandes y móviles)
        FormLayout formLayout = new FormLayout();
        formLayout.add(nombre, contrasena, tipoMetodologia, fechaInicio, descripcion);

        // Hacer que la descripción ocupe 2 columnas de ancho
        formLayout.setColspan(descripcion, 2);
        formLayout.setMaxWidth("700px");

        // 4. Configurar validaciones y enlace con los getters/setters del DTO
        configurarBinder();

        // 5. Botones de acción
        Button guardar = new Button("Guardar proyecto", e -> guardarProyecto());
        guardar.addThemeVariants(ButtonVariant.LUMO_PRIMARY); // Estilo botón principal azul

        Button limpiar = new Button("Limpiar", e -> binder.readBean(new ProyectoDto()));

        HorizontalLayout botones = new HorizontalLayout(guardar, limpiar);

        add(titulo, formLayout, botones);
    }

    private void configurarBinder() {
        // Enlaza el campo 'nombre' con getNombre() y setNombre() de ProyectoDto
        binder.forField(nombre)
                .asRequired("El nombre del proyecto es obligatorio")
                .withValidator(texto -> texto.length() >= 3, "Debe tener al menos 3 caracteres")
                .bind(ProyectoDto::getNombre, ProyectoDto::setNombre);

        binder.forField(fechaInicio)
                .asRequired("Selecciona una fecha de inicio")
                .bind(ProyectoDto::getFechaInicio, ProyectoDto::setFechaInicio);

        binder.forField(descripcion)
                .bind(ProyectoDto::getDescripcion, ProyectoDto::setDescripcion);

        binder.forField(contrasena)
                .withValidator(texto -> texto.length() >= 6, "Debe tener al menos 6 caracteres")
                .bind(ProyectoDto::getContrasena, ProyectoDto::setContrasena);

        binder.forField(tipoMetodologia)
                .bind(ProyectoDto::getTipoMetodologia, ProyectoDto::setTipoMetodologia);
    }

    private void guardarProyecto() {
        ProyectoDto dto = new ProyectoDto();
        try {
            // Valida todos los campos y vuelca los valores dentro del objeto 'dto'
            binder.writeBean(dto);

            // Aquí llamas a tu servicio de creación
            Customer currentCustomer = iSecurityService.getAuthenticatedUsuario()
                    .orElseThrow(() -> new RuntimeException("Sesión no válida"));
            TypeRol typeRol = iTypeRolService.getProdOwner();
            ProjectDto projectDto = builderToProjectDto(dto);
            ProjectDto projectDtoNew = iProjectService.saveProject(projectDto);

            iMemberProjectService.saveMemberProject(projectDtoNew.getId(), currentCustomer.getId(), typeRol.getId());

            Notification.show("Proyecto guardado correctamente")
                    .addThemeVariants(NotificationVariant.LUMO_SUCCESS);

            binder.readBean(new ProyectoDto()); // Limpia el formulario tras guardar
        } catch (ValidationException ex) {
            Notification.show("Por favor revisa los campos marcados en rojo")
                    .addThemeVariants(NotificationVariant.LUMO_ERROR);
        }
    }

    private static ProjectDto builderToProjectDto(ProyectoDto dto) {
        ProjectDto projectDto = new ProjectDto();
        projectDto.setDescripcion(dto.getDescripcion());
        projectDto.setNombre(dto.getNombre());
        projectDto.setFechaInicio(dto.getFechaInicio());
        projectDto.setTipoMetodologia(dto.getTipoMetodologia());
        projectDto.setContrasena(dto.getContrasena());
        return projectDto;
    }
}
