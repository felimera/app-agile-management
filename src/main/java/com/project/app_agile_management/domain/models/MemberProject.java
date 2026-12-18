package com.project.app_agile_management.domain.models;

import com.project.app_agile_management.domain.models.catalog.TypeRol;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "tbl_member_project")
public class MemberProject {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "mp_id")
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "mp_id_project",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_project_member")
    )
    private Project project;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "mp_id_customer",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_customer_member")
    )
    private Customer customer;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "mp_id_type_rol",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_type_rol_member")
    )
    private TypeRol typeRol;
}
