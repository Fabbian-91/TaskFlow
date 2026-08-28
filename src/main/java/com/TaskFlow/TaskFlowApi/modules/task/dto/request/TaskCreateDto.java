package com.TaskFlow.TaskFlowApi.modules.task.dto.request;

import com.TaskFlow.TaskFlowApi.modules.task.enums.TaskPriority;
import com.TaskFlow.TaskFlowApi.modules.task.enums.TaskStatus;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TaskCreateDto {
    @NotBlank(message = "El título no puede estar vacío")
    @Size(
            min = 4,
            max = 100,
            message = "El título debe tener entre 4 y 100 caracteres"
    )
    private String title;


    @Size(
            max = 500,
            message = "La descripción no puede superar los 500 caracteres"
    )
    private String description;


    @NotNull(message = "La prioridad no puede ser nula")
    private TaskPriority priority;


    @NotNull(message = "El usuario asignado no puede ser nulo")
    @Positive(message = "El id del usuario asignado debe ser positivo")
    private Long assignedToId;


    @NotNull(message = "El creador de la tarea no puede ser nulo")
    @Positive(message = "El id del creador debe ser positivo")
    private Long createdById;


    @NotNull(message = "La fecha límite no puede ser nula")
    @FutureOrPresent(message = "La fecha límite no puede estar en el pasado")
    private LocalDateTime dueDate;
}
