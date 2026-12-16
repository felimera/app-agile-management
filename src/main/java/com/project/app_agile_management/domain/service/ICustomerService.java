package com.project.app_agile_management.domain.service;

import com.project.app_agile_management.application.dto.back.CustomerDto;
import com.project.app_agile_management.domain.models.Customer;

import java.util.List;

public interface ICustomerService {
    List<CustomerDto> getAll();

    Customer saveCustomer(Customer customer);
}
