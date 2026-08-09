package com.TaskFlow.TaskFlowApi.modules.role.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RoleDtoRequestCreate {

    @NotBlank(message = "El nombre del rol es obligatorio")
    @Size(min = 3,max = 50,message = "El nombre debe tener minimo 3 caracteres y maximo 50")
    @Pattern(regexp = "^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+$",
            message = "El nombre solo puede contener letras y espacios" )
    private String name;
}