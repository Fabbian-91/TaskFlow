package com.TaskFlow.TaskFlowApi.modules.task.exception;

import com.TaskFlow.TaskFlowApi.common.exception.NotFoundException;

public class TaskNotFoundException extends NotFoundException {
    public TaskNotFoundException(String message) {
        super(message);
    }
}
