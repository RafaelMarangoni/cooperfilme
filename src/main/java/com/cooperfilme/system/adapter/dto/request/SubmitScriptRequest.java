package com.cooperfilme.system.adapter.dto.request;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class SubmitScriptRequest {

    private String clientUser;
    private String content;
    private String status;
    private String justification;
}
