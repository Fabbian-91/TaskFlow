package com.TaskFlow.TaskFlowApi.modules.user.dto.response;

import com.TaskFlow.TaskFlowApi.modules.role.dto.response.RoleDtoResponse;
import lombok.Data;

import java.util.Set;

@Data
public class UserDtoResponse {
    //Atributos del dto response
    private Long id;
    private String name;
    private String email;
    private boolean enabled;
    private Set<RoleDtoResponse> roles;
}
