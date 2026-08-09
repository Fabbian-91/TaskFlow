package com.TaskFlow.TaskFlowApi.modules.user.exception;

import com.TaskFlow.TaskFlowApi.common.exception.ConflictDataException;

public class UserConflictDataException extends ConflictDataException {

    public UserConflictDataException(String message) {
        super(message);
    }
}