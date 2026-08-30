package com.TaskFlow.TaskFlowApi.modules.task.controller;

import com.TaskFlow.TaskFlowApi.common.controller.ICrudController;
import com.TaskFlow.TaskFlowApi.common.response.ApiResponse;
import com.TaskFlow.TaskFlowApi.modules.task.dto.request.TaskCreateDto;
import com.TaskFlow.TaskFlowApi.modules.task.dto.request.TaskUpdateDto;
import com.TaskFlow.TaskFlowApi.modules.task.dto.response.TaskResponseDto;
import com.TaskFlow.TaskFlowApi.modules.task.service.contrat.ITaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Set;

@RequestMapping("api/Task")
@RestController
@RequiredArgsConstructor
public class TaskController implements ICrudController<TaskCreateDto, TaskUpdateDto, TaskResponseDto,Long> {
    //Inyección de dependicas
    private final ITaskService _taskService;

    @Override
    public ResponseEntity<ApiResponse<Set<TaskResponseDto>>> getAll() {
        Set<TaskResponseDto> response=_taskService.getAll();

        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("200","Tareas listadas exitosamente.",response));
    }

    @Override
    public ResponseEntity<ApiResponse<TaskResponseDto>> getById(Long aLong) {
        TaskResponseDto response=_taskService.getById(aLong);

        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("200","Tarea obtenida exitosamente",response));

    }

    @Override
    public ResponseEntity<ApiResponse<TaskResponseDto>> create(TaskCreateDto taskCreateDto) {
        TaskResponseDto response=_taskService.create(taskCreateDto);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>("201","Tarea creada exitosamente",response));
    }

    @Override
    public ResponseEntity<ApiResponse<TaskResponseDto>> update(Long aLong, TaskUpdateDto taskUpdateDto) {
        TaskResponseDto response=_taskService.update(aLong,taskUpdateDto);

        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("200","Tarea actualizada exitosamente",response));

    }

    @Override
    public ResponseEntity<ApiResponse<Void>> delete(Long aLong) {
        _taskService.delete(aLong);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("200","Tarea eliminada exitosamente"));
    }
}
