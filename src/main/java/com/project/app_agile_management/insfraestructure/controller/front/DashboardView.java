package com.project.app_agile_management.insfraestructure.controller.front;

import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;
import jakarta.annotation.security.PermitAll;

@Route(value = "", layout = MainLayout.class) // Ruta raíz tras hacer login
@PermitAll
public class DashboardView extends VerticalLayout {

    public DashboardView() {
        add(new H2("Panel Principal del Cliente"));
        add(new Paragraph("Contenido principal de la plataforma..."));
    }
}

