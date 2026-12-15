package com.project.app_agile_management.insfraestructure.controller.front;

import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.applayout.DrawerToggle;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.Scroller;
import com.vaadin.flow.component.sidenav.SideNav;
import com.vaadin.flow.component.sidenav.SideNavItem;
import com.vaadin.flow.spring.security.AuthenticationContext;
import jakarta.annotation.security.PermitAll;

@PermitAll // Solo accesible si el cliente inició sesión
public class MainLayout extends AppLayout {

    public MainLayout(AuthenticationContext authContext) {
        // 1. MENÚ HORIZONTAL SUPERIOR (Navbar)
        DrawerToggle toggle = new DrawerToggle(); // Botón hamburguesa para ocultar/mostrar el menú izquierdo
        H1 logo = new H1("Mi Plataforma");
        logo.getStyle().set("font-size", "var(--lumo-font-size-l)").set("margin", "0");

        Button logoutBtn = new Button("Cerrar sesión", e -> authContext.logout());

        HorizontalLayout header = new HorizontalLayout(toggle, logo, logoutBtn);
        header.setDefaultVerticalComponentAlignment(FlexComponent.Alignment.CENTER);
        header.expand(logo); // Empuja el botón de cerrar sesión hacia la derecha
        header.setWidthFull();
        header.addClassNames("py-0", "px-m");

        addToNavbar(header); // Agrega la barra horizontal arriba

        // 2. MENÚ LATERAL IZQUIERDO (Drawer)
        SideNav nav = new SideNav();
        nav.addItem(new SideNavItem("Inicio / Dashboard", DashboardView.class, VaadinIcon.DASHBOARD.create()));
//        nav.addItem(new SideNavItem("Mis Proyectos", ProyectosView.class, VaadinIcon.FOLDER.create()));
//        nav.addItem(new SideNavItem("Mi Perfil", PerfilView.class, VaadinIcon.USER.create()));

        Scroller scroller = new Scroller(nav);
        addToDrawer(scroller); // Agrega el menú al panel izquierdo
    }
}
