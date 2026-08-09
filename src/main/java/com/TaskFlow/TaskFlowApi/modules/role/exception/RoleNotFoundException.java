package com.TaskFlow.TaskFlowApi.modules.role.exception;

import com.TaskFlow.TaskFlowApi.common.exception.NotFoundException;

public class RoleNotFoundException extends NotFoundException {

    public RoleNotFoundException(String message) {
        super(message);
    }
}