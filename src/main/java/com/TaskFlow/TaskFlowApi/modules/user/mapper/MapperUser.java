package com.TaskFlow.TaskFlowApi.modules.user.mapper;

import com.TaskFlow.TaskFlowApi.modules.user.dto.request.UserDtoRequestCreate;
import com.TaskFlow.TaskFlowApi.modules.user.dto.request.UserDtoRequestUpdate;
import com.TaskFlow.TaskFlowApi.modules.user.dto.response.UserDtoResponse;
import com.TaskFlow.TaskFlowApi.modules.user.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MapperUser {
    //Entrada
    User toEntity(UserDtoRequestCreate request);
    User toEntity(UserDtoRequestUpdate request);


    //Salida
    UserDtoResponse toResponse(User user);
}
