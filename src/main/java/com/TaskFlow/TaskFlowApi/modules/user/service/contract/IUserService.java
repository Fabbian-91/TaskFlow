package com.TaskFlow.TaskFlowApi.modules.user.service.contract;

import com.TaskFlow.TaskFlowApi.common.service.ICrudService;
import com.TaskFlow.TaskFlowApi.modules.user.dto.request.UserDtoRequestCreate;
import com.TaskFlow.TaskFlowApi.modules.user.dto.request.UserDtoRequestUpdate;
import com.TaskFlow.TaskFlowApi.modules.user.dto.response.UserDtoResponse;

public interface IUserService extends ICrudService<
        UserDtoRequestCreate,
        UserDtoRequestUpdate,
        UserDtoResponse,
        Long
        > {
}