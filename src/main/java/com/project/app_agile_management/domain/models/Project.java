package com.project.app_agile_management.domain.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "tbl_project")
public class Project {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pro_id")
    private Long id;
    @Column(name = "pro_name")
    private String name;
    @Column(name = "pro_password_project")
    private String passwordProject;
    @Column(name = "pro_type_methodology")
    private String typeMethodology;
    @Column(name = "pro_description")
    private String description;
    @Column(name = "pro_start_date")
    private LocalDate starDate;
}
