package com.project.app_agile_management.domain.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "tbl_customer")
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cus_id")
    private Long id;
    @Column(name = "cus_name")
    private String name;
    @Column(name = "cus_email")
    private String email;
    @Column(name = "cus_phone")
    private String phone;
    @Column(name = "cus_password_hash")
    private String password;
    @Enumerated(EnumType.STRING)
    @Column(name = "cus_rol", nullable = false, columnDefinition = "ENUM('ADMINISTRATOR','CLIENT') DEFAULT 'CLIENT'")
    private Rol rol = Rol.CLIENT;
    @Column(name = "cus_enable", nullable = false)
    private Boolean isEnable = true;
}
