package com.TaskFlow.TaskFlowApi.modules.projectMember.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProjectMemberDtoRequestCreate {

    private Long projectId;

    private Long userId;

    private Long roleId;
}