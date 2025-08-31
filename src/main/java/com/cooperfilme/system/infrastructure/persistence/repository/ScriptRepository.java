package com.cooperfilme.system.infrastructure.persistence.repository;

import com.cooperfilme.system.infrastructure.persistence.entity.ScriptEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ScriptRepository extends JpaRepository<ScriptEntity, Long> {

    Optional<ScriptEntity> findById(Long id);

    Optional<List<ScriptEntity>> findByClientUser_email(String email);
}
