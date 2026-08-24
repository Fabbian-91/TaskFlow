package com.TaskFlow.TaskFlowApi.modules.projectMember.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProjectMemberDtoResponse {

    private Long id;

    private Long projectId;

    private Long userId;

    private Long roleId;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private boolean enabled;
}