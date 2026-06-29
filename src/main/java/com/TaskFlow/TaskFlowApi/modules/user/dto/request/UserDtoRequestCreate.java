package com.TaskFlow.TaskFlowApi.modules.user.dto.request;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserDtoRequestCreate {

    @NotBlank(message = "El name no puede estar vacio")
    @Size(min = 3, max = 100, message = "El nombre debe debe tener entre 3 y 100 carateres")
    @Pattern(regexp = "^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+$",
            message = "El nombre solo puede contener letras y espacios")
    private String name;

    @NotBlank(message = "El email no puede estar vacio")
    @Email(message = "El correo debe respetar formato de correo")
    @Size(max = 150, message = "El email no puede superar los 150 caracteres")
    private String email;

    @NotBlank(message = "La contraseña no puede estar vacia")
    @Size(min = 8, max = 64, message = "La contraseña debe tener entre 8 y 64 caracteres")
    @Pattern(
            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).+$",
            message = "La contraseña debe contener al menos una mayúscula, una minúscula y un número"
    )
    private String password;

    @NotNull(message = "El id del role no puede venir vacío")
    @Positive(message = "El id del role debe ser mayor a 0")
    private Long roleId;
}