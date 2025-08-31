package com.cooperfilme.system.domain.model;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class AuthDTO {
    private String email;
    private String password;
    private String accessToken;
    private Long expiresIn;
}
