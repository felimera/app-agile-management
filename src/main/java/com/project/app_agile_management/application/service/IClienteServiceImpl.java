package com.project.app_agile_management.application.service;

import com.project.app_agile_management.application.dto.front.RegistroDto;
import com.project.app_agile_management.domain.models.Customer;
import com.project.app_agile_management.domain.service.IClienteService;
import com.project.app_agile_management.domain.service.ICustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class IClienteServiceImpl implements IClienteService {
    private final PasswordEncoder passwordEncoder;
    private ICustomerService iCustomerService;

    @Autowired
    public IClienteServiceImpl(PasswordEncoder passwordEncoder, ICustomerService iCustomerService) {
        this.passwordEncoder = passwordEncoder;
        this.iCustomerService = iCustomerService;
    }

    @Override
    public void registrarCliente(RegistroDto dto) {
        if (dto.getContrasena().equals(dto.getVerificarContrasena())) {
            String passwordEncriptada = passwordEncoder.encode(dto.getContrasena());
            Customer customer = new Customer();
            customer.setName(dto.getNombre());
            customer.setPhone(dto.getTelefono());
            customer.setEmail(dto.getCorreo());
            customer.setPassword(passwordEncriptada);
            iCustomerService.saveCustomer(customer);
        }
    }
}
