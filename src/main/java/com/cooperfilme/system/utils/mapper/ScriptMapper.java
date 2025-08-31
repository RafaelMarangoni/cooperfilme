package com.cooperfilme.system.utils.mapper;

import com.cooperfilme.system.adapter.dto.request.SubmitScriptRequest;
import com.cooperfilme.system.adapter.dto.request.UpdateStatusRequest;
import com.cooperfilme.system.adapter.dto.request.VoteRequest;
import com.cooperfilme.system.adapter.dto.response.ScriptResponse;
import com.cooperfilme.system.domain.model.SubmitScriptDTO;
import com.cooperfilme.system.infrastructure.persistence.entity.ScriptEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ScriptMapper {

    @Mapping(target = "clientUser.email", source = "clientUser")
    SubmitScriptDTO toModel(SubmitScriptRequest request);

    SubmitScriptDTO toModel(VoteRequest request);

    SubmitScriptDTO toModel(ScriptEntity entity);

    ScriptResponse toResponse(SubmitScriptDTO dto);

    List<ScriptResponse> toResponse(List<SubmitScriptDTO> dto);

    ScriptEntity toEntity(SubmitScriptDTO dto);

    List<SubmitScriptDTO> toModel(List<ScriptEntity> all);

    @Mapping(target = "status", expression = "java(com.cooperfilme.system.domain.model.enums.ScriptStatus.fromStringValue(request.getNewStatus()))")
    SubmitScriptDTO toModel(UpdateStatusRequest request);
}
