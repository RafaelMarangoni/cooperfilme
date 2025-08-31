package com.cooperfilme.system.application.usecase.impl;

import com.cooperfilme.system.adapter.dto.response.ScriptResponse;
import com.cooperfilme.system.application.usecase.ScriptUseCase;
import com.cooperfilme.system.domain.model.SubmitScriptDTO;
import com.cooperfilme.system.domain.model.enums.ScriptStatus;
import com.cooperfilme.system.domain.service.ScriptService;
import com.cooperfilme.system.domain.validate.ScriptValidate;
import com.cooperfilme.system.utils.mapper.ScriptMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ScriptUseCaseImpl implements ScriptUseCase {

    private final ScriptValidate validate;
    private final ScriptMapper mapper;
    private final ScriptService service;

    @Override
    public ScriptResponse submit(SubmitScriptDTO dto) {
        validate.validateClientUser(dto);
        dto.setStatus(ScriptStatus.AGUARDANDO_ANALISE);
        dto.setApprovalNoVotes(0);
        dto.setApprovalYesVotes(0);
        dto.setSubmissionDate(Instant.now());
        return mapper.toResponse(service.create(dto));
    }

    @Override
    public void updateStatus(SubmitScriptDTO dto) {
        var exting = validate.findScript(dto);
        validate.validateStatusTransition(exting, dto);
        exting.setStatus(dto.getStatus());
        exting.setJustification(dto.getJustification());
        service.update(exting);
    }

    @Override
    public List<ScriptResponse> listAll() {
        return mapper.toResponse(service.listAll());
    }

    @Override
    public void vote(SubmitScriptDTO dto) {
        var scriptToVote = validate.findScript(dto);

        if (dto.getApproved()) {
            scriptToVote.setApprovalYesVotes(scriptToVote.getApprovalYesVotes() + 1);
        } else {
            scriptToVote.setApprovalNoVotes(scriptToVote.getApprovalNoVotes() + 1);
        }

        if (scriptToVote.getApprovalNoVotes() > 0) {
            scriptToVote.setStatus(ScriptStatus.RECUSADO);
        } else if (scriptToVote.getApprovalYesVotes() >= 3) {
            scriptToVote.setStatus(ScriptStatus.APROVADO);
        } else {
            validate.validateStatusTransition(scriptToVote, dto);
        }

        service.update(scriptToVote);
    }

    @Override
    public List<ScriptResponse> findByClientId(SubmitScriptDTO dto) {
        return mapper.toResponse(service.findByEmail(dto));
    }
}
