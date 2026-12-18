package com.project.app_agile_management.application.service;

import com.project.app_agile_management.domain.models.Customer;
import com.project.app_agile_management.domain.models.entity.CustomUserDetails;
import com.project.app_agile_management.domain.service.ISecurityService;
import com.vaadin.flow.spring.security.AuthenticationContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class ISecurityServiceImpl implements ISecurityService {
    private final AuthenticationContext authenticationContext;

    @Autowired
    public ISecurityServiceImpl(AuthenticationContext authenticationContext) {
        this.authenticationContext = authenticationContext;
    }

    @Override
    public Optional<Customer> getAuthenticatedUsuario() {
        return authenticationContext.getAuthenticatedUser(CustomUserDetails.class)
                .map(CustomUserDetails::getCustomer);
    }
}
