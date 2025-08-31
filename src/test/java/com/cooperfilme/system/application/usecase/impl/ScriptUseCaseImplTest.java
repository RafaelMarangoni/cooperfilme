package com.cooperfilme.system.application.usecase.impl;

import com.cooperfilme.system.adapter.dto.response.ScriptResponse;
import com.cooperfilme.system.domain.model.SubmitScriptDTO;
import com.cooperfilme.system.domain.model.enums.ScriptStatus;
import com.cooperfilme.system.domain.service.ScriptService;
import com.cooperfilme.system.domain.validate.ScriptValidate;
import com.cooperfilme.system.utils.mapper.ScriptMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import java.time.Instant;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ScriptUseCaseImplTest {

    @InjectMocks
    private ScriptUseCaseImpl useCase;

    @Mock
    private ScriptValidate validate;

    @Mock
    private ScriptMapper mapper;

    @Mock
    private ScriptService service;

    private SubmitScriptDTO dummyDto;
    private ScriptResponse dummyResponse;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);

        dummyDto = SubmitScriptDTO.builder()
                .id(1L)
                .clientUser(null)
                .content("Test content")
                .status(ScriptStatus.AGUARDANDO_ANALISE)
                .approvalYesVotes(0)
                .approvalNoVotes(0)
                .submissionDate(Instant.now())
                .build();

        dummyResponse = ScriptResponse.builder()
                .id(1L)
                .content("Test content")
                .status(ScriptStatus.AGUARDANDO_ANALISE.name())
                .build();
    }

    @Test
    void submit_shouldReturnScriptResponse() {
        when(mapper.toResponse(any(SubmitScriptDTO.class))).thenReturn(dummyResponse);
        when(service.create(any(SubmitScriptDTO.class))).thenReturn(dummyDto);

        ScriptResponse response = useCase.submit(dummyDto);

        verify(validate).validateClientUser(dummyDto);
        verify(service).create(dummyDto);
        verify(mapper).toResponse(dummyDto);

        assertNotNull(response);
        assertEquals(dummyResponse.getId(), response.getId());
    }

    @Test
    void updateStatus_shouldCallServiceUpdate() {
        SubmitScriptDTO nextDto = SubmitScriptDTO.builder()
                .id(1L)
                .status(ScriptStatus.EM_ANALISE)
                .justification("Test justification")
                .build();

        SubmitScriptDTO existingDto = SubmitScriptDTO.builder()
                .id(1L)
                .status(ScriptStatus.AGUARDANDO_ANALISE)
                .build();

        when(validate.findScript(nextDto)).thenReturn(existingDto);

        useCase.updateStatus(nextDto);

        verify(validate).validateStatusTransition(existingDto, nextDto);
        assertEquals(ScriptStatus.EM_ANALISE, existingDto.getStatus());
        assertEquals("Test justification", existingDto.getJustification());
        verify(service).update(existingDto);
    }

    @Test
    void listAll_shouldReturnMappedResponses() {
        List<SubmitScriptDTO> dtos = Arrays.asList(dummyDto);
        List<ScriptResponse> responses = Arrays.asList(dummyResponse);

        when(service.listAll()).thenReturn(dtos);
        when(mapper.toResponse(dtos)).thenReturn(responses);

        List<ScriptResponse> result = useCase.listAll();

        assertEquals(1, result.size());
        assertEquals(dummyResponse.getId(), result.get(0).getId());
        verify(service).listAll();
        verify(mapper).toResponse(dtos);
    }

    @Test
    void vote_shouldIncrementYesVotesAndApprove() {
        dummyDto.setApprovalYesVotes(2); // já tem 2 votos
        SubmitScriptDTO voteDto = SubmitScriptDTO.builder()
                .id(1L)
                .approved(true)
                .build();

        when(validate.findScript(voteDto)).thenReturn(dummyDto);

        useCase.vote(voteDto);

        assertEquals(3, dummyDto.getApprovalYesVotes());
        assertEquals(ScriptStatus.APROVADO, dummyDto.getStatus());
        verify(service).update(dummyDto);
    }

    @Test
    void vote_shouldIncrementNoVotesAndRefuse() {
        SubmitScriptDTO voteDto = SubmitScriptDTO.builder()
                .id(1L)
                .approved(false)
                .build();

        when(validate.findScript(voteDto)).thenReturn(dummyDto);

        useCase.vote(voteDto);

        assertEquals(1, dummyDto.getApprovalNoVotes());
        assertEquals(ScriptStatus.RECUSADO, dummyDto.getStatus());
        verify(service).update(dummyDto);
    }

    @Test
    void findByClientId_shouldReturnMappedResponses() {
        List<SubmitScriptDTO> dtos = Arrays.asList(dummyDto);
        List<ScriptResponse> responses = Arrays.asList(dummyResponse);

        when(service.findByEmail(dummyDto)).thenReturn(dtos);
        when(mapper.toResponse(dtos)).thenReturn(responses);

        List<ScriptResponse> result = useCase.findByClientId(dummyDto);

        assertEquals(1, result.size());
        assertEquals(dummyResponse.getId(), result.get(0).getId());
        verify(service).findByEmail(dummyDto);
        verify(mapper).toResponse(dtos);
    }
}
