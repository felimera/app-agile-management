package com.project.app_agile_management.domain.repository;

import com.project.app_agile_management.domain.models.MemberProject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IMemberProjectRepository extends JpaRepository<MemberProject, Long> {
}
