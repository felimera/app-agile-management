package com.project.app_agile_management.domain.service;

import com.project.app_agile_management.application.dto.back.ProjectDto;

public interface IProjectService {
    ProjectDto saveProject(ProjectDto projectDto);
}
