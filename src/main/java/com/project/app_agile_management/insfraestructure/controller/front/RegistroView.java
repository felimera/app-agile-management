package com.project.app_agile_management.insfraestructure.controller.front;

import com.project.app_agile_management.application.dto.front.RegistroDto;
import com.project.app_agile_management.domain.service.IClienteService;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.EmailField;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.component.textfield.PasswordField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.auth.AnonymousAllowed;


@Route("registro")
@AnonymousAllowed
public class RegistroView extends VerticalLayout {

    public RegistroView(IClienteService clienteService) {
        setAlignItems(Alignment.CENTER);

        TextField nombre = new TextField("Nombre completo");
        EmailField email = new EmailField("Correo electrónico");
        NumberField phone = new NumberField("Numero telefonico");
        PasswordField password = new PasswordField("Contraseña");
        PasswordField verifyPassword = new PasswordField("Verificar la contraseña");

        Button registrar = new Button("Crear cuenta", e -> {
            RegistroDto registroDto = new RegistroDto();
            registroDto.setNombre(nombre.getValue());
            registroDto.setTelefono(String.valueOf(phone.getValue()));
            registroDto.setCorreo(email.getValue());
            registroDto.setContrasena(password.getValue());
            registroDto.setVerificarContrasena(verifyPassword.getValue());
            clienteService.registrarCliente(registroDto);
            Notification.show("Cuenta creada con éxito");
            UI.getCurrent().navigate(LoginView.class); // Redirige al login
        });

        add(new H2("Crear cuenta de cliente"), nombre, email, phone, password, verifyPassword, registrar);
    }
}

