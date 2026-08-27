package com.TaskFlow.TaskFlowApi.modules.projectMember.exception;

import com.TaskFlow.TaskFlowApi.common.exception.ConflictDataException;

public class ProjectMemberConflictDataException extends ConflictDataException {
    public ProjectMemberConflictDataException(String message) {
        super(message);
    }
}
