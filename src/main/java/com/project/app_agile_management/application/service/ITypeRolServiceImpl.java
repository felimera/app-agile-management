package com.project.app_agile_management.application.service;

import com.project.app_agile_management.domain.models.catalog.TypeRol;
import com.project.app_agile_management.domain.repository.ITypeRolRepository;
import com.project.app_agile_management.domain.service.ITypeRolService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ITypeRolServiceImpl implements ITypeRolService {
    private ITypeRolRepository iTypeRolRepository;

    @Autowired
    public ITypeRolServiceImpl(ITypeRolRepository iTypeRolRepository) {
        this.iTypeRolRepository = iTypeRolRepository;
    }

    @Override
    public TypeRol getProdOwner() {
        return iTypeRolRepository.findById(1L).orElseThrow();
    }
}
