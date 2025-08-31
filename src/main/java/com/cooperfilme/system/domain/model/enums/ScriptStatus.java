package com.cooperfilme.system.domain.model.enums;

import com.cooperfilme.system.utils.exceptions.BusinessException;

import java.util.Arrays;

public enum ScriptStatus {
    AGUARDANDO_ANALISE,
    EM_ANALISE,
    AGUARDANDO_REVISAO,
    EM_REVISAO,
    AGUARDANDO_APROVACAO,
    EM_APROVACAO,
    APROVADO,
    RECUSADO;

    public static String toStringValue(ScriptStatus status) {
        return status == null ? null : status.name();
    }

    public static ScriptStatus fromStringValue(String value) {
        return Arrays.stream(ScriptStatus.values())
                .filter(ss -> ss.name().equalsIgnoreCase(value)) // ignora case
                .findFirst()
                .orElseThrow(() -> new BusinessException("Status not found: " + value));
    }

}
