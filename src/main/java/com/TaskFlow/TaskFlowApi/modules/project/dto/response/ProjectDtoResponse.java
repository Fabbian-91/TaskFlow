package com.TaskFlow.TaskFlowApi.modules.project.dto.response;

import com.TaskFlow.TaskFlowApi.modules.user.dto.response.UserDtoResponse;
import lombok.Data;

@Data
public class ProjectDtoResponse {
    private Long id;
    private String name;
    private String description;
    private UserDtoResponse owner;
    private boolean enable;
}
