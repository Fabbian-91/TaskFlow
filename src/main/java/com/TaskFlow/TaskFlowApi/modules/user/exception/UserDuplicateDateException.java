package com.TaskFlow.TaskFlowApi.modules.user.exception;

import com.TaskFlow.TaskFlowApi.common.exception.ConflictDataException;

public class UserDuplicateDateException extends ConflictDataException {

    public UserDuplicateDateException(String message) {
        super(message);
    }
}