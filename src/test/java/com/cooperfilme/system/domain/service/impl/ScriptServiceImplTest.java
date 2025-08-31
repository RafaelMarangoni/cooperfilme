package com.cooperfilme.system.domain.service.impl;

import com.cooperfilme.system.domain.model.ClientUserDTO;
import com.cooperfilme.system.domain.model.SubmitScriptDTO;
import com.cooperfilme.system.infrastructure.persistence.entity.ScriptEntity;
import com.cooperfilme.system.infrastructure.persistence.repository.ScriptRepository;
import com.cooperfilme.system.utils.exceptions.BusinessException;
import com.cooperfilme.system.utils.mapper.ScriptMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class ScriptServiceImplTest {

    @InjectMocks
    private ScriptServiceImpl service;

    @Mock
    private ScriptRepository repository;

    @Mock
    private ScriptMapper mapper;

    private SubmitScriptDTO dummyDto;
    private ScriptEntity dummyEntity;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);

        dummyDto = SubmitScriptDTO.builder()
                .id(1L)
                .content("Test script")
                .clientUser(ClientUserDTO.builder().email("client@test.com").build())
                .build();

        dummyEntity = ScriptEntity.builder()
                .id(1L)
                .content("Test script")
                .build();
    }

    @Test
    void create_shouldReturnDTO() {
        when(mapper.toEntity(dummyDto)).thenReturn(dummyEntity);
        when(repository.save(dummyEntity)).thenReturn(dummyEntity);
        when(mapper.toModel(dummyEntity)).thenReturn(dummyDto);

        SubmitScriptDTO result = service.create(dummyDto);

        assertNotNull(result);
        assertEquals(dummyDto.getId(), result.getId());
        verify(repository).save(dummyEntity);
    }

    @Test
    void findByEmail_shouldReturnList() {
        when(repository.findByClientUser_email("client@test.com")).thenReturn(Optional.of(List.of(dummyEntity)));
        when(mapper.toModel(dummyEntity)).thenReturn(dummyDto);

        List<SubmitScriptDTO> result = service.findByEmail(dummyDto);

        assertNotNull(result);
        verify(repository).findByClientUser_email("client@test.com");
    }

    @Test
    void findByEmail_shouldThrowBusinessException_ifNotFound() {
        when(repository.findByClientUser_email("client@test.com")).thenReturn(Optional.empty());

        BusinessException exception = assertThrows(BusinessException.class, () -> service.findByEmail(dummyDto));
        assertEquals("Script not found", exception.getMessage());
    }

    @Test
    void listAll_shouldReturnList() {
        when(repository.findAll()).thenReturn(List.of(dummyEntity));
        when(mapper.toModel(dummyEntity)).thenReturn(dummyDto);

        List<SubmitScriptDTO> result = service.listAll();

        assertNotNull(result);
        verify(repository).findAll();
    }

    @Test
    void update_shouldCallRepositorySave() {
        when(mapper.toEntity(dummyDto)).thenReturn(dummyEntity);

        service.update(dummyDto);

        verify(repository).save(dummyEntity);
    }
}
