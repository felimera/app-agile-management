package com.project.app_agile_management.domain.service;

import com.project.app_agile_management.application.dto.back.MemberProjectDto;
import com.project.app_agile_management.domain.models.MemberProject;

import java.util.List;

public interface IMemberProjectService {
    List<MemberProjectDto> getAll();

    MemberProject saveMemberProject(Long idProject, Long idCustomer, Long idTypeRol);
}
