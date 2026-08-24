package com.TaskFlow.TaskFlowApi.modules.projectMember.mapper;


import com.TaskFlow.TaskFlowApi.modules.projectMember.dto.request.ProjectMemberDtoRequestCreate;
import com.TaskFlow.TaskFlowApi.modules.projectMember.dto.request.ProjectMemberDtoRequestUpdate;
import com.TaskFlow.TaskFlowApi.modules.projectMember.dto.response.ProjectMemberDtoResponse;
import com.TaskFlow.TaskFlowApi.modules.projectMember.entity.ProjectMember;
import org.mapstruct.*;

@Mapper(componentModel="spring")
public interface MapperProjectMember {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "project", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "role", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "enabled", ignore = true)
    ProjectMember toEntity(ProjectMemberDtoRequestCreate request);



    @BeanMapping(
            nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
    )
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "project", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "role", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntity(
            ProjectMemberDtoRequestUpdate request,
            @MappingTarget ProjectMember projectMember
    );


    @Mapping(target = "projectId", source = "project.id")
    @Mapping(target = "userId", source = "user.id")
    @Mapping(target = "roleId", source = "role.id")
    ProjectMemberDtoResponse toResponse(ProjectMember projectMember);
}
