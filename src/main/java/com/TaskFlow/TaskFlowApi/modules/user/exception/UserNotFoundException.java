package com.TaskFlow.TaskFlowApi.modules.user.exception;

import com.TaskFlow.TaskFlowApi.common.exception.NotFoundException;

public class UserNotFoundException extends NotFoundException {

    public UserNotFoundException(String message) {
        super(message);
    }
}