package com.TaskFlow.TaskFlowApi.modules.task.service.contrat;

import com.TaskFlow.TaskFlowApi.common.service.ICrudService;
import com.TaskFlow.TaskFlowApi.modules.task.dto.request.TaskCreateDto;
import com.TaskFlow.TaskFlowApi.modules.task.dto.request.TaskUpdateDto;
import com.TaskFlow.TaskFlowApi.modules.task.dto.response.TaskResponseDto;
import com.TaskFlow.TaskFlowApi.modules.task.enums.TaskPriority;
import com.TaskFlow.TaskFlowApi.modules.task.enums.TaskStatus;

import java.util.List;

public interface ITaskService extends ICrudService<TaskCreateDto, TaskUpdateDto, TaskResponseDto, Long> {
    List<TaskResponseDto> findByProjectId(Long projectId);

    List<TaskResponseDto> findByAssignedToId(Long userId);

    List<TaskResponseDto> findByCreatedById(Long userId);

    List<TaskResponseDto> findByStatus(TaskStatus status);

    List<TaskResponseDto> findByPriority(TaskPriority priority);
}
