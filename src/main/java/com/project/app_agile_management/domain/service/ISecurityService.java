package com.project.app_agile_management.domain.service;

import com.project.app_agile_management.domain.models.Customer;

import java.util.Optional;

public interface ISecurityService {
    Optional<Customer> getAuthenticatedUsuario();
}
