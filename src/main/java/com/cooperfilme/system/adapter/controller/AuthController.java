package com.cooperfilme.system.adapter.controller;

import com.cooperfilme.system.adapter.dto.request.LoginRequest;
import com.cooperfilme.system.adapter.dto.response.LoginResponse;
import com.cooperfilme.system.application.usecase.AuthUseCase;
import com.cooperfilme.system.utils.mapper.AuthMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthUseCase useCase;
    private final AuthMapper mapper;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        return ResponseEntity.ok(useCase.login(mapper.toModel(request)));
    }
}
