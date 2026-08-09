package com.TaskFlow.TaskFlowApi.common.exception;

public abstract class ConflictDataException extends RuntimeException {

    public ConflictDataException(String message) {
        super(message);
    }
}