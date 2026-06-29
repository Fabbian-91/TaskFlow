package com.TaskFlow.TaskFlowApi.modules.role.dto.response;

import lombok.Data;

@Data
public class RoleDtoResponse {
    private Long id;
    private String name;
    private boolean enabled;
}
