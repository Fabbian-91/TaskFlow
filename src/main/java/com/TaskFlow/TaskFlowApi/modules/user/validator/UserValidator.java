package com.TaskFlow.TaskFlowApi.modules.user.validator;

import com.TaskFlow.TaskFlowApi.common.validator.EntityValidator;
import com.TaskFlow.TaskFlowApi.modules.user.dto.request.UserDtoRequestCreate;
import com.TaskFlow.TaskFlowApi.modules.user.dto.request.UserDtoRequestUpdate;
import com.TaskFlow.TaskFlowApi.modules.user.entity.User;
import com.TaskFlow.TaskFlowApi.modules.user.exception.UserConflictDataException;
import com.TaskFlow.TaskFlowApi.modules.user.exception.UserNotFoundException;
import com.TaskFlow.TaskFlowApi.modules.user.repository.IUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserValidator implements EntityValidator<User, UserDtoRequestCreate, Long> {

    private final IUserRepository userRepository;

    @Override
    public User getOrThrow(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(
                        "El usuario con id %d no existe.".formatted(userId)
                ));
    }

    @Override
    public void validateRequest(UserDtoRequestCreate request) {
        if (request == null) {
            throw new UserConflictDataException(
                    "Para crear un usuario todos los campos son requeridos."
            );
        }

        if (request.getName() == null || request.getName().isBlank()) {
            throw new UserConflictDataException(
                    "El nombre del usuario es requerido."
            );
        }

        if (request.getEmail() == null || request.getEmail().isBlank()) {
            throw new UserConflictDataException(
                    "El correo del usuario es requerido."
            );
        }

        if (request.getPassword() == null || request.getPassword().isBlank()) {
            throw new UserConflictDataException(
                    "La contraseña del usuario es requerida."
            );
        }

        if (request.getRoleId() == null) {
            throw new UserConflictDataException(
                    "El rol del usuario es requerido."
            );
        }

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new UserConflictDataException(
                    "El correo '%s' ya está registrado.".formatted(request.getEmail())
            );
        }
    }

    public void validateUpdateRequest(UserDtoRequestUpdate request, User userActual) {
        if (request == null) {
            throw new UserConflictDataException(
                    "Para actualizar un usuario todos los campos son requeridos."
            );
        }

        if (request.getName() == null || request.getName().isBlank()) {
            throw new UserConflictDataException(
                    "El nombre del usuario es requerido."
            );
        }

        if (request.getEmail() == null || request.getEmail().isBlank()) {
            throw new UserConflictDataException(
                    "El correo del usuario es requerido."
            );
        }

        if (request.getPassword() == null || request.getPassword().isBlank()) {
            throw new UserConflictDataException(
                    "La contraseña del usuario es requerida."
            );
        }

        if (request.getRoleId() == null) {
            throw new UserConflictDataException(
                    "El rol del usuario es requerido."
            );
        }

        if (!userActual.getEmail().equalsIgnoreCase(request.getEmail())
                && userRepository.existsByEmail(request.getEmail())) {
            throw new UserConflictDataException(
                    "El correo '%s' ya está registrado.".formatted(request.getEmail())
            );
        }
    }

    @Override
    public void validateExists(Long userId) {
        if (!userRepository.existsById(userId)) {
            throw new UserNotFoundException(
                    "El usuario con id %d no existe.".formatted(userId)
            );
        }
    }
}