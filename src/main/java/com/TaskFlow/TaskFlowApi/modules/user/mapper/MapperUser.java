package com.TaskFlow.TaskFlowApi.modules.user.mapper;

import com.TaskFlow.TaskFlowApi.modules.user.dto.request.UserDtoRequestCreate;
import com.TaskFlow.TaskFlowApi.modules.user.dto.request.UserDtoRequestUpdate;
import com.TaskFlow.TaskFlowApi.modules.user.dto.response.UserDtoResponse;
import com.TaskFlow.TaskFlowApi.modules.user.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface MapperUser {
    //Entrada
    @Mapping(target = "id",ignore = true)
    @Mapping(target = "roles",ignore = true)
    User toEntity(UserDtoRequestCreate request);

    @Mapping(target = "id",ignore = true)
    @Mapping(target = "roles",ignore = true)
    void updateEntity(
            UserDtoRequestUpdate request,
            @MappingTarget User user
    );


    UserDtoResponse toResponse(User user);
}
