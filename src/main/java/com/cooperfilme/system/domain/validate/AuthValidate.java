package com.cooperfilme.system.domain.validate;

import com.cooperfilme.system.domain.model.AuthDTO;

public interface AuthValidate {

    AuthDTO loadUserByUsername(AuthDTO dto);
}