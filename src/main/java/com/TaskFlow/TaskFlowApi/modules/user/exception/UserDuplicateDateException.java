package com.TaskFlow.TaskFlowApi.modules.user.exception;

public class UserDuplicateDateException extends RuntimeException {
    public UserDuplicateDateException(String message) {
        super(message);
    }
}
