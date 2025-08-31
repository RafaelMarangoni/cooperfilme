package com.cooperfilme.system.infrastructure.persistence.entity;

import com.cooperfilme.system.domain.model.enums.RoleEnum;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users_roles")
@Getter @Setter @NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserRolesEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(unique = true, nullable = false)
    private String email;

    private String password;

    @Enumerated(EnumType.STRING)
    private RoleEnum role;
}