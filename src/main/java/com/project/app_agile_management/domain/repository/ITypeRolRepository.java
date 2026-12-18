package com.project.app_agile_management.domain.repository;

import com.project.app_agile_management.domain.models.catalog.TypeRol;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ITypeRolRepository extends JpaRepository<TypeRol,Long> {
}
