package com.project.app_agile_management.domain.models.catalog;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "ctg_type_rol")
public class TypeRol {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "tr_id")
    private Long id;
    @Column(name = "tr_name")
    private String name;
    @Column(name = "tr_description")
    private String description;
    @Column(name = "tr_enable")
    private Boolean enable;
}
