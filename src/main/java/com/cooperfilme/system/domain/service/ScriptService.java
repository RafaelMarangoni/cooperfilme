package com.cooperfilme.system.domain.service;

import com.cooperfilme.system.domain.model.SubmitScriptDTO;

import java.util.List;

public interface ScriptService {
    SubmitScriptDTO create(SubmitScriptDTO dto);

    List<SubmitScriptDTO> findByEmail(SubmitScriptDTO dto);

    List<SubmitScriptDTO> listAll();

    void update(SubmitScriptDTO exting);

}
