package com.project.app_agile_management.insfraestructure.config;

import com.project.app_agile_management.insfraestructure.controller.front.LoginView;
import com.project.app_agile_management.insfraestructure.exception.SecurityConfigurationException;
import com.vaadin.flow.spring.security.VaadinSecurityConfigurer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@EnableWebSecurity
@Configuration
public class SecurityConfig {

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) {
        try {
            http.authorizeHttpRequests(auth -> auth
                    // Rutas públicas (Swagger / OpenAPI y registro)
                    .requestMatchers(
                            "/registro",
                            "/swagger-ui.html",
                            "/swagger-ui/**",
                            "/v3/api-docs/**",
                            "/swagger-resources/**",
                            "/webjars/**",
                            "/api/**" // <-- Permite probar tus endpoints desde Swagger sin login
                    ).permitAll()
            );
            // Ignorar CSRF en las rutas REST para que funcionen POST/PUT/DELETE en Swagger
            http.csrf(csrf -> csrf
                    .ignoringRequestMatchers("/api/**")
            );

            // Aplicar la configuración de seguridad de Vaadin 25
            http.with(VaadinSecurityConfigurer.vaadin(), configurer -> configurer.loginView(LoginView.class));

            return http.build();
        } catch (Exception e) {
            throw new SecurityConfigurationException("Error al configurar la cadena de seguridad HTTP", e);
        }
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
