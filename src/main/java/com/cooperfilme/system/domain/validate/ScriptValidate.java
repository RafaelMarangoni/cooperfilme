package com.cooperfilme.system.domain.validate;

import com.cooperfilme.system.domain.model.SubmitScriptDTO;

public interface ScriptValidate {

    void validateStatusTransition(SubmitScriptDTO exiting, SubmitScriptDTO next);

    SubmitScriptDTO findScript(SubmitScriptDTO dto);

    void validateClientUser(SubmitScriptDTO dto);
}
