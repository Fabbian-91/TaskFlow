package com.TaskFlow.TaskFlowApi.modules.task.dto.response;

import com.TaskFlow.TaskFlowApi.modules.task.enums.TaskPriority;
import com.TaskFlow.TaskFlowApi.modules.task.enums.TaskStatus;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TaskResponseDto {
    private Long id;

    private String title;

    private String description;

    private TaskStatus status;

    private TaskPriority priority;

    private LocalDateTime dueDate;

    private LocalDateTime createdAt;

    private LocalDateTime updateAt;

    private Long projectId;

    private Long assignedToId;

    private Long createdById;
}
