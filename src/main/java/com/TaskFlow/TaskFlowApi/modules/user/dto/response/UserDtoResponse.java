package com.TaskFlow.TaskFlowApi.modules.user.dto.response;

import com.TaskFlow.TaskFlowApi.modules.role.dto.response.RoleDtoResponse;
import lombok.Data;

@Data
public class UserDtoResponse {
    //Atributos del dto response
    private int id;
    private String name;
    private String email;
    private boolean enabled;
    private RoleDtoResponse role;
}
