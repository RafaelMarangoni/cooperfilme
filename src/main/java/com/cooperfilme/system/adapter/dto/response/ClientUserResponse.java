package com.cooperfilme.system.adapter.dto.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class ClientUserResponse {

    private Long id;
    private String name;
    private String email;
    private String phone;
}
