package com.TaskFlow.TaskFlowApi.modules.role.service.contract;



import com.TaskFlow.TaskFlowApi.common.service.CrudService;
import com.TaskFlow.TaskFlowApi.modules.role.dto.request.RoleDtoRequestCreate;
import com.TaskFlow.TaskFlowApi.modules.role.dto.request.RoleDtoRequestUpdate;
import com.TaskFlow.TaskFlowApi.modules.role.dto.response.RoleDtoResponse;

public interface IRoleService extends CrudService<RoleDtoRequestCreate, RoleDtoRequestUpdate, RoleDtoResponse,Long> {

}
