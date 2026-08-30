package com.TaskFlow.TaskFlowApi.modules.task.mapper;
import com.TaskFlow.TaskFlowApi.modules.task.dto.request.TaskCreateDto;
import com.TaskFlow.TaskFlowApi.modules.task.dto.request.TaskUpdateDto;
import com.TaskFlow.TaskFlowApi.modules.task.dto.response.TaskResponseDto;
import com.TaskFlow.TaskFlowApi.modules.task.entity.Task;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface MapperTask {

    //Create entity
    @Mapping(target = "id",ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "project", ignore = true)
    @Mapping(target = "assignedTo", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updateAt", ignore = true)
    Task toEntity(TaskCreateDto request);

    //Response Entity
    TaskResponseDto toResponse( Task task);

    //Update Entity
    @BeanMapping(
            nullValuePropertyMappingStrategy =NullValuePropertyMappingStrategy.IGNORE
    )
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "project", ignore = true)
    @Mapping(target = "assignedTo", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updateAt", ignore = true)
    void toUpdate(TaskUpdateDto request, @MappingTarget Task task);
}
