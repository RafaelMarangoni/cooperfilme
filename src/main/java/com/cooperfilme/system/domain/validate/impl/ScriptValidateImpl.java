package com.cooperfilme.system.domain.validate.impl;

import com.cooperfilme.system.domain.model.SubmitScriptDTO;
import com.cooperfilme.system.domain.model.enums.RoleEnum;
import com.cooperfilme.system.domain.model.enums.ScriptStatus;
import com.cooperfilme.system.domain.validate.ScriptValidate;
import com.cooperfilme.system.infrastructure.persistence.repository.ClientUserRepository;
import com.cooperfilme.system.infrastructure.persistence.repository.ScriptRepository;
import com.cooperfilme.system.utils.exceptions.BusinessException;
import com.cooperfilme.system.utils.exceptions.ConflictException;
import com.cooperfilme.system.utils.mapper.ScriptMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Objects;

import static com.cooperfilme.system.domain.model.enums.ScriptStatus.AGUARDANDO_REVISAO;
import static com.cooperfilme.system.domain.model.enums.ScriptStatus.EM_ANALISE;

@Component
@RequiredArgsConstructor
public class ScriptValidateImpl implements ScriptValidate {

    private final ScriptRepository repository;
    private final ClientUserRepository clientUserRepository;
    private final ScriptMapper mapper;


    @Override
    public SubmitScriptDTO findScript(SubmitScriptDTO dto) {
        var entity = mapper.toEntity(dto);
        var responseEntitie = repository.findById(entity.getId()).orElseThrow(() -> new BusinessException("Script not found"));
        if (Objects.equals(responseEntitie.getStatus(), ScriptStatus.APROVADO.name())
                || Objects.equals(responseEntitie.getStatus(), ScriptStatus.RECUSADO.name())) {
            throw new ConflictException("Script already validated, no further votes allowed");
        }
        return mapper.toModel(responseEntitie);

    }

    @Override
    public void validateClientUser(SubmitScriptDTO dto) {
        var userEntity = clientUserRepository.findByEmail(dto.getClientUser().getEmail()).orElseThrow(() -> new BusinessException("Client user not found"));
        dto.getClientUser().setId(userEntity.getId());
    }

    @Override
    public void validateStatusTransition(SubmitScriptDTO exiting, SubmitScriptDTO next) {

        switch (exiting.getStatus()) {
            case AGUARDANDO_ANALISE:
                if (next.getStatus() != EM_ANALISE) throw new BusinessException("Invalid workflow");
                break;
            case EM_ANALISE:
                if (next.getPermission().getRole() != RoleEnum.ANALISTA)
                    throw new BusinessException("Only Analysts can change this status");
                if (!(next.getStatus() == AGUARDANDO_REVISAO || next.getStatus() == ScriptStatus.RECUSADO))
                    throw new BusinessException("Invalid workflow");
                break;
            case AGUARDANDO_REVISAO:
                if (next.getPermission().getRole() != RoleEnum.REVISOR || next.getStatus() != ScriptStatus.EM_REVISAO)
                    throw new BusinessException("Invalid workflow");
                break;
            case EM_REVISAO:
                if (next.getPermission().getRole() != RoleEnum.REVISOR || next.getStatus() != ScriptStatus.AGUARDANDO_APROVACAO)
                    throw new BusinessException("Invalid workflow");
                break;
            case AGUARDANDO_APROVACAO:
            case EM_APROVACAO:
                if (next.getPermission().getRole() != RoleEnum.APROVADOR)
                    throw new BusinessException("Only Approvers can vote");
                break;
            default:
                throw new BusinessException("Invalid or finalized workflow");
        }
    }
}