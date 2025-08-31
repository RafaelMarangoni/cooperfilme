package com.cooperfilme.system.application.usecase.impl;


import com.cooperfilme.system.adapter.dto.response.LoginResponse;
import com.cooperfilme.system.application.usecase.AuthUseCase;
import com.cooperfilme.system.domain.model.AuthDTO;
import com.cooperfilme.system.domain.validate.AuthValidate;
import com.cooperfilme.system.utils.mapper.AuthMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthUseCaseImpl implements AuthUseCase {

    private final AuthValidate validate;
    private final AuthMapper mapper;

    @Override
    public LoginResponse login(AuthDTO dto) {

        return mapper.toResponse(validate.loadUserByUsername(dto));

    }
}

