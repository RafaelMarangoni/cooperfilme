package com.cooperfilme.system.application.usecase;

import com.cooperfilme.system.adapter.dto.response.ScriptResponse;
import com.cooperfilme.system.domain.model.SubmitScriptDTO;

import java.util.List;

public interface ScriptUseCase {
    ScriptResponse submit(SubmitScriptDTO request);

    void updateStatus(SubmitScriptDTO dto);

    List<ScriptResponse> listAll();

    void vote( SubmitScriptDTO request);

    List<ScriptResponse> findByClientId(SubmitScriptDTO dto);
}
