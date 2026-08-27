package com.TaskFlow.TaskFlowApi.modules.projectMember.exception;

import com.TaskFlow.TaskFlowApi.common.exception.NotFoundException;

public class ProjectMemberNotFoundException extends NotFoundException {
    public ProjectMemberNotFoundException(String message) {
        super(message);
    }
}
