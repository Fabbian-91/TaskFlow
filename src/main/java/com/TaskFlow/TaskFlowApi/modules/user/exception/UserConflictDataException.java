package com.TaskFlow.TaskFlowApi.modules.user.exception;

public class UserConflictDataException extends RuntimeException {
    public UserConflictDataException(String message) {
        super(message);
    }
}
