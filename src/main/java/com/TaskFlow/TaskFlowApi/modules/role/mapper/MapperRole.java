package com.TaskFlow.TaskFlowApi.modules.role.mapper;

import com.TaskFlow.TaskFlowApi.modules.role.dto.request.RoleDtoRequestCreate;
import com.TaskFlow.TaskFlowApi.modules.role.dto.request.RoleDtoRequestUpdate;
import com.TaskFlow.TaskFlowApi.modules.role.dto.response.RoleDtoResponse;
import com.TaskFlow.TaskFlowApi.modules.role.entity.Role;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface MapperRole {
    //Entrada
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "enabled", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "users", ignore = true)
    Role toEntity(RoleDtoRequestCreate request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "enabled", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "users", ignore = true)
    void updateEntity(
            RoleDtoRequestUpdate request,
            @MappingTarget Role role
    );

   //Salida
    @Mapping(target = "enabled", ignore = true)
    RoleDtoResponse toResponse(Role role);
}
