package com.TaskFlow.TaskFlowApi.modules.project.exception;

import com.TaskFlow.TaskFlowApi.common.exception.NotFoundException;

public class ProjectNotFoundException extends NotFoundException {

    public ProjectNotFoundException(String message) {
        super(message);
    }
}