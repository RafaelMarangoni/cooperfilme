package com.cooperfilme.system.domain.model;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class ClientUserDTO {

    private Long id;
    private String name;
    private String email;
    private String phone;

}
