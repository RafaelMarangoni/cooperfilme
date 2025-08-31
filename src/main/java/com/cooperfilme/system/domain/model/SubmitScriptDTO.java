package com.cooperfilme.system.domain.model;

import com.cooperfilme.system.domain.model.enums.ScriptStatus;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@Builder
public class SubmitScriptDTO {

    private Long id;
    private String content;
    private ClientUserDTO clientUser;
    private ScriptStatus status;
    private String justification;
    private Instant submissionDate;
    private RolesDTO permission;
    private Integer approvalYesVotes;
    private Integer approvalNoVotes;
    private Boolean approved;
}
