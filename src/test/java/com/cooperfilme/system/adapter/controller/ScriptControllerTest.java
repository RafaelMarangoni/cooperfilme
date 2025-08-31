package com.cooperfilme.system.adapter.controller;

import com.cooperfilme.system.adapter.dto.request.SubmitScriptRequest;
import com.cooperfilme.system.adapter.dto.request.UpdateStatusRequest;
import com.cooperfilme.system.adapter.dto.request.VoteRequest;
import com.cooperfilme.system.adapter.dto.response.ScriptResponse;
import com.cooperfilme.system.application.usecase.ScriptUseCase;
import com.cooperfilme.system.domain.model.SubmitScriptDTO;
import com.cooperfilme.system.infrastructure.config.security.SecurityConfigTest;
import com.cooperfilme.system.utils.mapper.ScriptMapper;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ScriptController.class)
@Import(SecurityConfigTest.class)
class ScriptControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private ScriptUseCase useCase;

    @MockBean
    private ScriptMapper mapper;

    private SubmitScriptDTO dummyDto;
    private ScriptResponse response;

    @BeforeEach
    void setup() {
        dummyDto = SubmitScriptDTO.builder()
                .id(1L)
                .content("Test script content")
                .build();

        response = ScriptResponse.builder()
                .id(1L)
                .content("teste")
                .justification("teste")
                .status("TESTE")
                .build();
    }

    @Test
    @WithMockUser
    void submitScript_shouldReturnCreated() throws Exception {
        SubmitScriptRequest request = SubmitScriptRequest.builder()
                .content("Test script content")
                .clientUser("joao@teste.com")
                .build();

        when(mapper.toModel(any(SubmitScriptRequest.class))).thenReturn(dummyDto);
        when(useCase.submit(any(SubmitScriptDTO.class))).thenReturn(response);

        mockMvc.perform(post("/scripts/submit")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(dummyDto.getId()));
    }

    @Test
    @WithMockUser(roles = "ANALISTA")
    void updateStatus_asAnalista_shouldReturnOk() throws Exception {
        UpdateStatusRequest request = UpdateStatusRequest.builder()
                .newStatus("EM_ANALISE")
                .justification("Testing status update")
                .build();

        when(mapper.toModel(any(UpdateStatusRequest.class))).thenReturn(dummyDto);
        doNothing().when(useCase).updateStatus(any(SubmitScriptDTO.class));


        mockMvc.perform(put("/scripts/1/status")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(roles = "APROVADOR")
    void vote_asAprovador_shouldReturnNoContent() throws Exception {
        VoteRequest request = VoteRequest.builder()
                .approved(true)
                .build();

        when(mapper.toModel(any(VoteRequest.class))).thenReturn(dummyDto);
        doNothing().when(useCase).vote(any(SubmitScriptDTO.class));

        mockMvc.perform(put("/scripts/1/vote")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isNoContent());
    }

    @Test
    @WithMockUser
    void listScripts_shouldReturnOk() throws Exception {
        when(useCase.listAll()).thenReturn(Collections.emptyList());
        mockMvc.perform(get("/scripts"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray());
    }

    @Test
    @WithMockUser
    void checkStatus_shouldReturnScriptsForClient() throws Exception {
        when(useCase.findByClientId(any(SubmitScriptDTO.class))).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/scripts/client")
                        .param("email", "client@example.com"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray());
    }
}
