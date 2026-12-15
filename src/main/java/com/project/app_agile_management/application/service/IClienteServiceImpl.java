package com.project.app_agile_management.application.service;

import com.project.app_agile_management.domain.service.IClienteService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class IClienteServiceImpl implements IClienteService {
    private final PasswordEncoder passwordEncoder;

    public IClienteServiceImpl(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void registrarCliente(String nombre, String email, String password) {
        String passwordEncriptada = passwordEncoder.encode(password);
        // Aquí llamas a tu repositorio JPA para guardar el usuario en MySQL
    }
}
