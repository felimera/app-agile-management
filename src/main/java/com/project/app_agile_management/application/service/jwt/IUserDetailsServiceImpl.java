package com.project.app_agile_management.application.service.jwt;

import com.project.app_agile_management.domain.models.Customer;
import com.project.app_agile_management.domain.repository.ICustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IUserDetailsServiceImpl implements UserDetailsService {

    private final ICustomerRepository iCustomerRepository;

    @Autowired
    public IUserDetailsServiceImpl(ICustomerRepository iCustomerRepository) {
        this.iCustomerRepository = iCustomerRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // 1. Buscar customer en MySQL/H2 (puede ser por email o username)
        Customer customer = iCustomerRepository.findByEmail(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + username));
        // 2. Convertir los roles de tu entidad al formato que entiende Spring Security ("ROLE_...")
        List<GrantedAuthority> authorities = List.of(new SimpleGrantedAuthority("ROLE_" + customer.getRol()));
        // 3. Retornar el objeto User de Spring Security (verificará la contraseña con BCrypt)
        return new org.springframework.security.core.userdetails.User(
                customer.getEmail(),
                customer.getPassword(), // Debe estar encriptada con BCrypt en la BD
                customer.getIsEnable(),    // Si el customer está activo
                true, true, true,
                authorities
        );
    }
}

