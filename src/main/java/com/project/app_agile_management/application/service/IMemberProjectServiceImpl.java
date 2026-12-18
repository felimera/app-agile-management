package com.project.app_agile_management.application.service;

import com.project.app_agile_management.application.dto.back.CustomerDto;
import com.project.app_agile_management.application.dto.back.MemberProjectDto;
import com.project.app_agile_management.application.dto.back.ProjectDto;
import com.project.app_agile_management.domain.models.Customer;
import com.project.app_agile_management.domain.models.MemberProject;
import com.project.app_agile_management.domain.models.Project;
import com.project.app_agile_management.domain.models.catalog.TypeRol;
import com.project.app_agile_management.domain.repository.ICustomerRepository;
import com.project.app_agile_management.domain.repository.IMemberProjectRepository;
import com.project.app_agile_management.domain.repository.IProjectRepository;
import com.project.app_agile_management.domain.repository.ITypeRolRepository;
import com.project.app_agile_management.domain.service.IMemberProjectService;
import ma.glasnost.orika.MapperFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class IMemberProjectServiceImpl implements IMemberProjectService {
    private IMemberProjectRepository iMemberProjectRepository;
    private IProjectRepository iProjectRepository;
    private ICustomerRepository iCustomerRepository;
    private ITypeRolRepository iTypeRolRepository;
    private MapperFacade mapperFacade;

    @Autowired
    public IMemberProjectServiceImpl(IMemberProjectRepository iMemberProjectRepository, IProjectRepository iProjectRepository, ICustomerRepository iCustomerRepository, ITypeRolRepository iTypeRolRepository, MapperFacade mapperFacade) {
        this.iMemberProjectRepository = iMemberProjectRepository;
        this.iProjectRepository = iProjectRepository;
        this.iCustomerRepository = iCustomerRepository;
        this.iTypeRolRepository = iTypeRolRepository;
        this.mapperFacade = mapperFacade;
    }

    @Override
    public List<MemberProjectDto> getAll() {
        List<MemberProject> memberProjectList = iMemberProjectRepository.findAll();
        if (!memberProjectList.isEmpty()) {
            List<MemberProjectDto> dtoList = new ArrayList<>();
            Map<Customer, List<MemberProject>> customerListMap = memberProjectList.stream().collect(Collectors.groupingBy(MemberProject::getCustomer));
            for (Map.Entry<Customer, List<MemberProject>> listEntry : customerListMap.entrySet()) {
                CustomerDto customerDto = mapperFacade.map(listEntry.getKey(), CustomerDto.class);
                List<ProjectDto> projectDtoList = listEntry.getValue().stream().map(memberProject -> mapperFacade.map(memberProject.getProject(), ProjectDto.class)).toList();
                MemberProjectDto dto = new MemberProjectDto();
                dto.setProjectDtoList(projectDtoList);
                dto.setCustomerDto(customerDto);
                dtoList.add(dto);
            }
            return dtoList;
        } else
            return new ArrayList<>();
    }

    @Override
    public MemberProject saveMemberProject(Long idProject, Long idCustomer, Long idTypeRol) {
        Optional<Project> projectOptional = iProjectRepository.findById(idProject);
        Optional<Customer> customerOptional = iCustomerRepository.findById(idCustomer);
        Optional<TypeRol> typeRolOptional = iTypeRolRepository.findById(idTypeRol);

        if (projectOptional.isPresent() && customerOptional.isPresent() && typeRolOptional.isPresent()) {
            MemberProject member = new MemberProject();
            member.setProject(projectOptional.get());
            member.setCustomer(customerOptional.get());
            member.setTypeRol(typeRolOptional.get());
            return iMemberProjectRepository.save(member);
        }
        return null;
    }
}
