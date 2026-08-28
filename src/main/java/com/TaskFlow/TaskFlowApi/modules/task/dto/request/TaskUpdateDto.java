package com.TaskFlow.TaskFlowApi.modules.task.dto.request;

import com.TaskFlow.TaskFlowApi.modules.task.enums.TaskPriority;
import com.TaskFlow.TaskFlowApi.modules.task.enums.TaskStatus;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TaskUpdateDto {
    @Size(
            min = 4,
            max = 100,
            message = "El título debe tener entre 4 y 100 caracteres"
    )
    @Pattern(
            regexp = ".*\\S.*",
            message = "El título no puede estar vacío"
    )
    private String title;


    @Size(
            max = 500,
            message = "La descripción no puede superar los 500 caracteres"
    )
    private String description;


    private TaskStatus status;


    private TaskPriority priority;


    @FutureOrPresent(
            message = "La fecha límite no puede estar en el pasado"
    )
    private LocalDateTime dueDate;


    @Positive(
            message = "El id del proyecto debe ser positivo"
    )
    private Long projectId;


    @Positive(
            message = "El id del usuario asignado debe ser positivo"
    )
    private Long assignedToId;
}
