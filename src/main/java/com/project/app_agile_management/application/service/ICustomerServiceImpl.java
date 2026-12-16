package com.project.app_agile_management.application.service;

import com.project.app_agile_management.application.dto.back.CustomerDto;
import com.project.app_agile_management.domain.models.Customer;
import com.project.app_agile_management.domain.repository.ICustomerRepository;
import com.project.app_agile_management.domain.service.ICustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ICustomerServiceImpl implements ICustomerService {
    private ICustomerRepository iCustomerRepository;

    @Autowired
    public ICustomerServiceImpl(ICustomerRepository iCustomerRepository) {
        this.iCustomerRepository = iCustomerRepository;
    }

    @Override
    public List<CustomerDto> getAll() {
        List<Customer> customerList = iCustomerRepository.findAll();
        if (customerList.isEmpty())
            return new ArrayList<>();
        else
            return customerList
                    .stream()
                    .map(customer -> {
                        CustomerDto customerDto = new CustomerDto();
                        customerDto.setId(customer.getId());
                        customerDto.setNombre(customer.getName());
                        customerDto.setCorreo(customer.getEmail());
                        customerDto.setTelefono(customer.getPhone());
                        customerDto.setRol(customer.getRol().name());
                        customerDto.setIsHabilitado(customer.getIsEnable());
                        return customerDto;
                    }).toList();
    }

    @Override
    public Customer saveCustomer(Customer customer) {
        return iCustomerRepository.save(customer);
    }
}
