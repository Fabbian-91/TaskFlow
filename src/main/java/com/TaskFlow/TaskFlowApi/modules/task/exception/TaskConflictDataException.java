package com.TaskFlow.TaskFlowApi.modules.task.exception;

import com.TaskFlow.TaskFlowApi.common.exception.ConflictDataException;


public class TaskConflictDataException extends ConflictDataException {
    public TaskConflictDataException(String message) {
        super(message);
    }
}
