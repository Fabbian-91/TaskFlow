package com.TaskFlow.TaskFlowApi.modules.role.exception;

import com.TaskFlow.TaskFlowApi.common.exception.ConflictDataException;

public class RoleConflictDataException extends ConflictDataException {

    public RoleConflictDataException(String message) {
        super(message);
    }
}