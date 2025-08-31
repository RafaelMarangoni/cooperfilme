package com.cooperfilme.system.adapter.dto.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class ScriptResponse {

    private Long id;
    private String status;
    private String content;
    private String justification;
    private ClientUserResponse clientUser;
}
