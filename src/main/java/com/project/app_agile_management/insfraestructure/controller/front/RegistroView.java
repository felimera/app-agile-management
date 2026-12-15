package com.project.app_agile_management.insfraestructure.controller.front;

import com.project.app_agile_management.domain.service.IClienteService;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.EmailField;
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
        PasswordField password = new PasswordField("Contraseña");

        Button registrar = new Button("Crear cuenta", e -> {
            clienteService.registrarCliente(nombre.getValue(), email.getValue(), password.getValue());
            Notification.show("Cuenta creada con éxito");
            UI.getCurrent().navigate(LoginView.class); // Redirige al login
        });

        add(new H2("Crear cuenta de cliente"), nombre, email, password, registrar);
    }
}

