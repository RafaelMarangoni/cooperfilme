package com.cooperfilme.system.application.usecase;

import com.cooperfilme.system.adapter.dto.request.LoginRequest;
import com.cooperfilme.system.adapter.dto.response.LoginResponse;
import com.cooperfilme.system.domain.model.AuthDTO;

public interface AuthUseCase {
    public LoginResponse login(AuthDTO dto);
}
