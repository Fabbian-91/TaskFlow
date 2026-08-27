package com.TaskFlow.TaskFlowApi.modules.projectMember.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProjectMemberDtoRequestCreate {
    @NotNull(message = "El id del proyecto no puede ser nulo")
    @Positive(message = "El id del proyecto debe ser positivo")
    private Long projectId;

    @NotNull(message = "El id del usuario no puede ser nulo")
    @Positive(message = "El id del usuario debe ser positivo")
    private Long userId;

    @NotNull(message = "El id del rol no puede ser nulo")
    @Positive(message = "El id del rol debe ser positivo")
    private Long roleId;
}