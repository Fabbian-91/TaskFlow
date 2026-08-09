package com.TaskFlow.TaskFlowApi.modules.project.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;

import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ProjectDtoRequestCreate {
    //Validar el nombre del proyecto
    @NotBlank(message = "El nombre del proyecto es obligatorio.")
    @Size(max = 100, message = "El nombre del proyecto no puede superar los 100 caracteres.")
    private String name;

    //Validar la descripción del proyecto
    @Size(max = 500, message = "La descripción del proyecto no puede superar los 500 caracteres.")
    private String description;

    //Validar que reciba dueño del proyecto
    @NotNull(message = "El identificador del propietario es obligatorio.")
    private Long ownerId;
}
