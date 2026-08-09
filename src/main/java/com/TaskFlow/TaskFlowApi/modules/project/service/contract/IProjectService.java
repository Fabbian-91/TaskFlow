package com.TaskFlow.TaskFlowApi.modules.project.service.contract;

import com.TaskFlow.TaskFlowApi.common.service.ICrudService;
import com.TaskFlow.TaskFlowApi.modules.project.dto.request.ProjectDtoRequestCreate;
import com.TaskFlow.TaskFlowApi.modules.project.dto.request.ProjectDtoRequestUpdate;
import com.TaskFlow.TaskFlowApi.modules.project.dto.response.ProjectDtoResponse;

public interface IProjectService extends ICrudService<ProjectDtoRequestCreate, ProjectDtoRequestUpdate, ProjectDtoResponse,Long> {
}
