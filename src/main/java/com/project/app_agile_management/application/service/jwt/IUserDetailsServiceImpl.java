package com.project.app_agile_management.application.service.jwt;

import com.project.app_agile_management.domain.models.Customer;
import com.project.app_agile_management.domain.models.entity.CustomUserDetails;
import com.project.app_agile_management.domain.repository.ICustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class IUserDetailsServiceImpl implements UserDetailsService {

    private final ICustomerRepository iCustomerRepository;

    @Autowired
    public IUserDetailsServiceImpl(ICustomerRepository iCustomerRepository) {
        this.iCustomerRepository = iCustomerRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Customer customer = iCustomerRepository.findByEmail(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + username));
        return new CustomUserDetails(customer);
    }
}

