package com.project.app_agile_management.insfraestructure.controller.front;

import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.login.LoginForm;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.router.RouterLink;
import com.vaadin.flow.server.auth.AnonymousAllowed;

@Route("login")
@AnonymousAllowed
public class LoginView extends VerticalLayout {

    public LoginView() {
        setSizeFull();
        setAlignItems(Alignment.CENTER);
        setJustifyContentMode(JustifyContentMode.CENTER);

        LoginForm loginForm = new LoginForm();
        loginForm.setAction("login"); // Conecta directamente con Spring Security

        RouterLink linkRegistro = new RouterLink("¿No tienes cuenta? Regístrate aquí", RegistroView.class);

        add(new H1("Bienvenido"), loginForm, linkRegistro);
    }
}

