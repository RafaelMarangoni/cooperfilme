package com.cooperfilme.system.domain.service.impl;

import com.cooperfilme.system.domain.model.SubmitScriptDTO;
import com.cooperfilme.system.domain.service.ScriptService;
import com.cooperfilme.system.infrastructure.persistence.repository.ScriptRepository;
import com.cooperfilme.system.utils.exceptions.BusinessException;
import com.cooperfilme.system.utils.mapper.ScriptMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ScriptServiceImpl implements ScriptService {

    private final ScriptRepository repository;
    private final ScriptMapper mapper;

    @Override
    public SubmitScriptDTO create(SubmitScriptDTO dto) {
        return mapper.toModel(repository.save(mapper.toEntity(dto)));
    }

    @Override
    public List<SubmitScriptDTO> findByEmail(SubmitScriptDTO dto) {
        return mapper.toModel(repository.findByClientUser_email(dto.getClientUser().getEmail())
                .orElseThrow(() -> new BusinessException("Script not found")));
    }

    @Override
    public List<SubmitScriptDTO> listAll() {
        return mapper.toModel(repository.findAll());
    }

    @Override
    public void update(SubmitScriptDTO exiting) {
        repository.save(mapper.toEntity(exiting));
    }
}
