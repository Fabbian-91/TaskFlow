package com.TaskFlow.TaskFlowApi.modules.project.exception;

import com.TaskFlow.TaskFlowApi.common.exception.ConflictDataException;

public class ProjectConflictDataException extends ConflictDataException {

    public ProjectConflictDataException(String message) {
        super(message);
    }
}