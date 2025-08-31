package com.cooperfilme.system.utils.mapper;

import com.cooperfilme.system.adapter.dto.request.LoginRequest;
import com.cooperfilme.system.adapter.dto.response.LoginResponse;
import com.cooperfilme.system.domain.model.AuthDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AuthMapper {

    AuthDTO toModel(LoginRequest request);

    LoginResponse toResponse(AuthDTO authDTO);
}
