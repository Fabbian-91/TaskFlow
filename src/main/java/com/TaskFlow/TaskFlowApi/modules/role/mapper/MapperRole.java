package com.TaskFlow.TaskFlowApi.modules.role.mapper;

import com.TaskFlow.TaskFlowApi.modules.role.dto.request.RoleDtoRequestCreate;
import com.TaskFlow.TaskFlowApi.modules.role.dto.request.RoleDtoRequestUpdate;
import com.TaskFlow.TaskFlowApi.modules.role.dto.response.RoleDtoResponse;
import com.TaskFlow.TaskFlowApi.modules.role.entity.Role;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MapperRole {
    //Entrada
    Role toEntity(RoleDtoRequestCreate request);
    Role toEntity(RoleDtoRequestUpdate request);


    //Salida
    RoleDtoResponse toResponse(Role role);
}
