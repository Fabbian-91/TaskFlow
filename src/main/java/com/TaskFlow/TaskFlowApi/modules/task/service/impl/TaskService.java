package com.TaskFlow.TaskFlowApi.modules.task.service.impl;


import com.TaskFlow.TaskFlowApi.modules.task.dto.request.TaskCreateDto;
import com.TaskFlow.TaskFlowApi.modules.task.dto.request.TaskUpdateDto;
import com.TaskFlow.TaskFlowApi.modules.task.dto.response.TaskResponseDto;
import com.TaskFlow.TaskFlowApi.modules.task.entity.Task;
import com.TaskFlow.TaskFlowApi.modules.task.enums.TaskPriority;
import com.TaskFlow.TaskFlowApi.modules.task.enums.TaskStatus;
import com.TaskFlow.TaskFlowApi.modules.task.mapper.MapperTask;
import com.TaskFlow.TaskFlowApi.modules.task.repository.ITaskRepository;
import com.TaskFlow.TaskFlowApi.modules.task.service.contrat.ITaskService;
import com.TaskFlow.TaskFlowApi.modules.task.validator.TaskValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TaskService implements ITaskService {
    // Dependencias principales de Task
    private final ITaskRepository taskRepository;
    private final MapperTask mapperTask;
    private final TaskValidator taskValidator;


    @Override
    public List<TaskResponseDto> findByProjectId(Long projectId) {

        // Verificamos que el proyecto exista
        taskValidator.getProjectOrThrow(projectId);

        return taskRepository.findByProjectId(projectId)
                .stream()
                .map(mapperTask::toResponse)
                .toList();
    }


    @Override
    public List<TaskResponseDto> findByAssignedToId(Long userId) {

        // Verificamos que el usuario exista
        taskValidator.getUserOrThrow(userId);

        return taskRepository.findByAssignedToId(userId)
                .stream()
                .map(mapperTask::toResponse)
                .toList();
    }


    @Override
    public List<TaskResponseDto> findByCreatedById(Long userId) {

        // Verificamos que el creador exista
        taskValidator.getUserOrThrow(userId);

        return taskRepository.findByCreatedById(userId)
                .stream()
                .map(mapperTask::toResponse)
                .toList();
    }


    @Override
    public List<TaskResponseDto> findByStatus(TaskStatus status) {

        return taskRepository.findByStatus(status)
                .stream()
                .map(mapperTask::toResponse)
                .toList();
    }


    @Override
    public List<TaskResponseDto> findByPriority(TaskPriority priority) {

        return taskRepository.findByPriority(priority)
                .stream()
                .map(mapperTask::toResponse)
                .toList();
    }


    @Override
    public TaskResponseDto create(TaskCreateDto request) {

        // Validamos las relaciones del request
        taskValidator.validateRequest(request);

        // Convertimos el DTO en entidad
        Task task = mapperTask.toEntity(request);

        // Asignamos los usuarios reales
        task.setAssignedTo(
                taskValidator.getUserOrThrow(request.getAssignedToId())
        );

        task.setCreatedBy(
                taskValidator.getUserOrThrow(request.getCreatedById())
        );

        // Guardamos la tarea
        Task savedTask = taskRepository.save(task);

        return mapperTask.toResponse(savedTask);
    }


    @Override
    public Set<TaskResponseDto> getAll() {

        return taskRepository.findAll()
                .stream()
                .map(mapperTask::toResponse)
                .collect(Collectors.toSet());
    }


    @Override
    public TaskResponseDto getById(Long id) {

        // Buscamos la tarea o lanzamos excepción
        Task task = taskValidator.getOrThrow(id);

        return mapperTask.toResponse(task);
    }


    @Override
    public TaskResponseDto update(Long id, TaskUpdateDto request) {

        // Buscamos la tarea actual
        Task task = taskValidator.getOrThrow(id);

        // Validamos los datos que quieran cambiar
        taskValidator.validateUpdateRequest(request);

        // Actualizamos solo los campos enviados
        mapperTask.toUpdate(request, task);

        // Cambiamos el usuario asignado si llegó uno nuevo
        if (request.getAssignedToId() != null) {
            task.setAssignedTo(
                    taskValidator.getUserOrThrow(request.getAssignedToId())
            );
        }

        // Cambiamos el proyecto si llegó uno nuevo
        if (request.getProjectId() != null) {
            task.setProject(
                    taskValidator.getProjectOrThrow(request.getProjectId())
            );
        }

        // Marcamos cuándo se actualizó
        task.setUpdateAt(LocalDateTime.now());

        Task updatedTask = taskRepository.save(task);

        return mapperTask.toResponse(updatedTask);
    }


    @Override
    public boolean delete(Long id) {

        // Primero comprobamos que exista
        Task task = taskValidator.getOrThrow(id);

        task.setStatus(TaskStatus.DELETED);

        return true;
    }
}
