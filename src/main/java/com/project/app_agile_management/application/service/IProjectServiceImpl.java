package com.project.app_agile_management.application.service;

import com.project.app_agile_management.application.dto.back.ProjectDto;
import com.project.app_agile_management.domain.models.Project;
import com.project.app_agile_management.domain.repository.IProjectRepository;
import com.project.app_agile_management.domain.service.IProjectService;
import ma.glasnost.orika.MapperFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class IProjectServiceImpl implements IProjectService {
    private IProjectRepository iProjectRepository;
    private MapperFacade mapperFacade;

    @Autowired
    public IProjectServiceImpl(IProjectRepository iProjectRepository, MapperFacade mapperFacade) {
        this.iProjectRepository = iProjectRepository;
        this.mapperFacade = mapperFacade;
    }

    @Override
    public ProjectDto saveProject(ProjectDto projectDto) {
        Project project = mapperFacade.map(projectDto, Project.class);
        Project projectNew = iProjectRepository.save(project);
        return mapperFacade.map(projectNew, ProjectDto.class);
    }
}
