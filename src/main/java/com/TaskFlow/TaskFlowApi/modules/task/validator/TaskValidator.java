package com.TaskFlow.TaskFlowApi.modules.task.validator;

import com.TaskFlow.TaskFlowApi.common.validator.IEntityValidator;
import com.TaskFlow.TaskFlowApi.modules.project.entity.Project;
import com.TaskFlow.TaskFlowApi.modules.project.exception.ProjectNotFoundException;
import com.TaskFlow.TaskFlowApi.modules.project.repository.IProjectRepository;
import com.TaskFlow.TaskFlowApi.modules.task.dto.request.TaskCreateDto;
import com.TaskFlow.TaskFlowApi.modules.task.dto.request.TaskUpdateDto;
import com.TaskFlow.TaskFlowApi.modules.task.entity.Task;
import com.TaskFlow.TaskFlowApi.modules.task.exception.TaskConflictDataException;
import com.TaskFlow.TaskFlowApi.modules.task.exception.TaskNotFoundException;
import com.TaskFlow.TaskFlowApi.modules.task.repository.ITaskRepository;
import com.TaskFlow.TaskFlowApi.modules.user.entity.User;
import com.TaskFlow.TaskFlowApi.modules.user.exception.UserNotFoundException;
import com.TaskFlow.TaskFlowApi.modules.user.repository.IUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TaskValidator implements IEntityValidator<Task, TaskCreateDto,Long> {
    private final ITaskRepository taskRepository;
    private final IUserRepository userRepository;
    private final IProjectRepository projectRepository;


    @Override
    public Task getOrThrow(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() ->
                        new TaskNotFoundException(
                                "No existe una tarea con el id: " + id
                        )
                );
    }

    @Override
    public void validateRequest(TaskCreateDto request) {

        getUserOrThrow(request.getAssignedToId());

        getUserOrThrow(request.getCreatedById());
    }

    @Override
    public void validateExists(Long id) {

        if (!taskRepository.existsById(id)) {
            throw new TaskNotFoundException(
                    "No existe una tarea con el id: " + id
            );
        }
    }

    public void validateUpdateRequest(TaskUpdateDto request) {

        if (request.getAssignedToId() != null) {
            getUserOrThrow(request.getAssignedToId());
        }

        if (request.getProjectId() != null) {
            getProjectOrThrow(request.getProjectId());
        }
    }

    public User getUserOrThrow(Long userId) {

        return userRepository.findById(userId)
                .orElseThrow(() ->
                        new UserNotFoundException(
                                "No existe un usuario con el id: " + userId
                        )
                );
    }

    public Project getProjectOrThrow(Long projectId) {

        return projectRepository.findById(projectId)
                .orElseThrow(() ->
                        new ProjectNotFoundException(
                                "No existe un proyecto con el id: " + projectId
                        )
                );
    }

    public void validateTaskBelongsToProject(
            Long taskId,
            Long projectId
    ) {

        if (!taskRepository.existsByIdAndProjectId(taskId, projectId)) {

            throw new TaskConflictDataException(
                    "La tarea no pertenece al proyecto indicado"
            );
        }
    }
}
