package com.project.app_agile_management.application.dto.back;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class MemberProjectDto {
    private Long idMemberProject;
    private Long idTypeRol;
    private CustomerDto customerDto;
    private List<ProjectDto> projectDtoList;
}
