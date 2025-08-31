package com.cooperfilme.system.infrastructure.persistence.repository;

import com.cooperfilme.system.infrastructure.persistence.entity.UserRolesEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRolesRepository extends JpaRepository<UserRolesEntity, Long> {
    Optional<UserRolesEntity> findByEmail(String email);
}
