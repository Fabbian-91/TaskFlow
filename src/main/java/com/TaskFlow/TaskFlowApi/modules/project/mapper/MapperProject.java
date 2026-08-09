package com.TaskFlow.TaskFlowApi.modules.project.mapper;

import com.TaskFlow.TaskFlowApi.modules.project.dto.request.ProjectDtoRequestCreate;
import com.TaskFlow.TaskFlowApi.modules.project.dto.request.ProjectDtoRequestUpdate;
import com.TaskFlow.TaskFlowApi.modules.project.dto.response.ProjectDtoResponse;
import com.TaskFlow.TaskFlowApi.modules.project.entity.Project;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.stereotype.Component;

@Mapper(componentModel = "spring")
public interface MapperProject {
    //Mappear datos de entrada
    @Mapping(target = "id",ignore = true)
    @Mapping(target = "owner",ignore = true)
    Project toEntity(ProjectDtoRequestCreate dto);

    @Mapping(target = "id",ignore = true)
    @Mapping(target = "owner",ignore = true)
    Project toEntity(ProjectDtoRequestUpdate dto);

    //Mappear datos de salida
    ProjectDtoResponse toResponse(Project project);
}
