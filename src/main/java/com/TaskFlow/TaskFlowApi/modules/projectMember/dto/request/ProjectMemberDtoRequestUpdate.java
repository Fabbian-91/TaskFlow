package com.TaskFlow.TaskFlowApi.modules.projectMember.dto.request;

import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProjectMemberDtoRequestUpdate {

    @Positive(message = "El id del rol debe ser positivo")
    private Long roleId;

    private Boolean enabled;
}