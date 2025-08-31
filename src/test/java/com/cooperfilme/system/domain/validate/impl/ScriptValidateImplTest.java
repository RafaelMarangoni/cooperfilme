package com.cooperfilme.system.domain.validate.impl;

import com.cooperfilme.system.domain.model.ClientUserDTO;
import com.cooperfilme.system.domain.model.SubmitScriptDTO;
import com.cooperfilme.system.domain.model.RolesDTO;
import com.cooperfilme.system.domain.model.enums.RoleEnum;
import com.cooperfilme.system.domain.model.enums.ScriptStatus;
import com.cooperfilme.system.infrastructure.persistence.entity.ClientUserEntity;
import com.cooperfilme.system.infrastructure.persistence.entity.ScriptEntity;
import com.cooperfilme.system.infrastructure.persistence.repository.ClientUserRepository;
import com.cooperfilme.system.infrastructure.persistence.repository.ScriptRepository;
import com.cooperfilme.system.utils.exceptions.BusinessException;
import com.cooperfilme.system.utils.exceptions.ConflictException;
import com.cooperfilme.system.utils.mapper.ScriptMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.util.Optional;

import static com.cooperfilme.system.domain.model.enums.ScriptStatus.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ScriptValidateImplTest {

    @InjectMocks
    private ScriptValidateImpl validate;

    @Mock
    private ScriptRepository repository;

    @Mock
    private ClientUserRepository clientUserRepository;

    @Mock
    private ScriptMapper mapper;

    private SubmitScriptDTO dummyDto;
    private ScriptEntity dummyEntity;
    private ClientUserEntity dummyClientEntity;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);

        dummyClientEntity = ClientUserEntity.builder()
                .id(1L)
                .email("client@test.com")
                .build();

        dummyDto = SubmitScriptDTO.builder()
                .id(1L)
                .content("Test script")
                .clientUser(ClientUserDTO.builder().email("client@test.com").build())
                .status(AGUARDANDO_ANALISE)
                .build();

        dummyEntity = ScriptEntity.builder()
                .id(1L)
                .content("Test script")
                .status(AGUARDANDO_ANALISE.name())
                .clientUser(dummyClientEntity)
                .build();
    }

    @Test
    void findScript_shouldReturnModel() {
        when(mapper.toEntity(dummyDto)).thenReturn(dummyEntity);
        when(repository.findById(1L)).thenReturn(Optional.of(dummyEntity));
        when(mapper.toModel(dummyEntity)).thenReturn(dummyDto);

        SubmitScriptDTO result = validate.findScript(dummyDto);

        assertNotNull(result);
        assertEquals(dummyDto.getId(), result.getId());
        verify(repository).findById(1L);
        verify(mapper).toModel(dummyEntity);
    }

    @Test
    void findScript_shouldThrowConflictException_ifAlreadyApprovedOrRefused() {
        dummyEntity.setStatus(ScriptStatus.APROVADO.name());
        when(mapper.toEntity(dummyDto)).thenReturn(dummyEntity);
        when(repository.findById(1L)).thenReturn(Optional.of(dummyEntity));

        ConflictException exception = assertThrows(ConflictException.class, () -> validate.findScript(dummyDto));
        assertEquals("Script already validated, no further votes allowed", exception.getMessage());
    }

    @Test
    void validateClientUser_shouldSetClientId() {
        when(clientUserRepository.findByEmail("client@test.com")).thenReturn(Optional.of(dummyClientEntity));

        validate.validateClientUser(dummyDto);

        assertEquals(dummyClientEntity.getId(), dummyDto.getClientUser().getId());
        verify(clientUserRepository).findByEmail("client@test.com");
    }

    @Test
    void validateClientUser_shouldThrowBusinessException_ifClientNotFound() {
        when(clientUserRepository.findByEmail("client@test.com")).thenReturn(Optional.empty());

        BusinessException exception = assertThrows(BusinessException.class, () -> validate.validateClientUser(dummyDto));
        assertEquals("Client user not found", exception.getMessage());
    }

    @Test
    void validateStatusTransition_shouldPassForValidTransitions() {
        SubmitScriptDTO nextDto = SubmitScriptDTO.builder()
                .status(EM_ANALISE)
                .permission(RolesDTO.builder().role(RoleEnum.ANALISTA).build())
                .build();

        // AGUARDANDO_ANALISE -> EM_ANALISE
        validate.validateStatusTransition(dummyDto, nextDto);
    }

    @Test
    void validateStatusTransition_shouldThrowBusinessException_forInvalidTransition() {
        SubmitScriptDTO nextDto = SubmitScriptDTO.builder()
                .status(AGUARDANDO_REVISAO)
                .permission(RolesDTO.builder().role(RoleEnum.ANALISTA).build())
                .build();

        BusinessException exception = assertThrows(BusinessException.class, () -> validate.validateStatusTransition(dummyDto, nextDto));
        assertEquals("Invalid workflow", exception.getMessage());
    }
}