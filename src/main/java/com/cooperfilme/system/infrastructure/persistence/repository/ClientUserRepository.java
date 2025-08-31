package com.cooperfilme.system.infrastructure.persistence.repository;

import com.cooperfilme.system.infrastructure.persistence.entity.ClientUserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ClientUserRepository extends JpaRepository<ClientUserEntity, Long> {

    Optional<ClientUserEntity> findByEmail(String name);
}
