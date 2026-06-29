package com.TaskFlow.TaskFlowApi.modules.role.exception;

public class RoleConflictDataException extends RuntimeException {
    public RoleConflictDataException(String message) {
        super(message);
    }
}
