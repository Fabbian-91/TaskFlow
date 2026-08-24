package com.TaskFlow.TaskFlowApi.modules.projectMember.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProjectMemberDtoRequestUpdate {

    private Long roleId;

    private Boolean enabled;
}