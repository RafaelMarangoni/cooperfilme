package com.cooperfilme.system.adapter.controller;

import com.cooperfilme.system.adapter.dto.request.SubmitScriptRequest;
import com.cooperfilme.system.adapter.dto.request.UpdateStatusRequest;
import com.cooperfilme.system.adapter.dto.request.VoteRequest;
import com.cooperfilme.system.adapter.dto.response.ScriptResponse;
import com.cooperfilme.system.application.usecase.ScriptUseCase;
import com.cooperfilme.system.domain.model.ClientUserDTO;
import com.cooperfilme.system.domain.model.RolesDTO;
import com.cooperfilme.system.domain.model.SubmitScriptDTO;
import com.cooperfilme.system.utils.mapper.ScriptMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

import static com.cooperfilme.system.domain.model.RolesDTO.extractRoleFromContext;

@RestController
@RequestMapping("/scripts")
@RequiredArgsConstructor
public class ScriptController {

    private final ScriptUseCase useCase;
    private final ScriptMapper mapper;

    @PostMapping("/submit")
    public ResponseEntity<?> submit(@RequestBody @Valid SubmitScriptRequest request) {

        var response = useCase.submit(mapper.toModel(request));
        return ResponseEntity
                .created(URI.create("/scripts/" + response.getId()))
                .body(response);
    }

    @PreAuthorize("hasAnyRole('ANALISTA','REVISOR')")
    @PutMapping("/{id}/status")
    public ResponseEntity<?> updateStatus(@RequestBody UpdateStatusRequest request,
                                          @PathVariable Long id) {

        var dto = mapper.toModel(request);
        RolesDTO rolesDTO = extractRoleFromContext();
        dto.setId(id);
        dto.setPermission(rolesDTO);
        useCase.updateStatus(dto);
        return ResponseEntity.ok().build();
    }

    @PreAuthorize("hasRole('APROVADOR')")
    @PutMapping("/{id}/vote")
    public ResponseEntity<?> vote(@RequestBody @Valid VoteRequest request,
                                  @PathVariable Long id) {

        RolesDTO rolesDTO = extractRoleFromContext();
        var dto = mapper.toModel(request);
        dto.setPermission(rolesDTO);
        dto.setId(id);
        useCase.vote(dto);
        return ResponseEntity.noContent().build();
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping
    public ResponseEntity<List<ScriptResponse>> list() {
        return ResponseEntity.ok(useCase.listAll());
    }

    @GetMapping("/client")
    public ResponseEntity<List<ScriptResponse>> checkStatus(@RequestParam String email) {
        var clientUser = ClientUserDTO.builder().email(email).build();
        return ResponseEntity.ok(useCase.findByClientId(SubmitScriptDTO.builder().clientUser(clientUser).build()));
    }
}
