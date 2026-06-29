package com.TaskFlow.TaskFlowApi.modules.role.validator;

import com.TaskFlow.TaskFlowApi.common.validator.EntityValidator;
import com.TaskFlow.TaskFlowApi.modules.role.dto.request.RoleDtoRequestCreate;
import com.TaskFlow.TaskFlowApi.modules.role.entity.Role;
import com.TaskFlow.TaskFlowApi.modules.role.exception.RoleConflictDataException;
import com.TaskFlow.TaskFlowApi.modules.role.repository.IRoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RoleValidator implements EntityValidator<Role, RoleDtoRequestCreate, Long> {

    private final IRoleRepository roleRepository;

    @Override
    public Role getOrThrow(Long roleId) {
        return roleRepository.findById(roleId)
                .orElseThrow(() -> new RuntimeException(
                        "El rol con id %d no existe".formatted(roleId)
                ));
    }

    @Override
    public void validateRequest(RoleDtoRequestCreate request) {
        if (request == null) {
            throw new RoleConflictDataException(
                    "Para crear un rol todos los campos son requeridos."
            );
        }

        if (request.getName() == null || request.getName().isBlank()) {
            throw new RoleConflictDataException(
                    "El nombre del rol es requerido."
            );
        }

        if (roleRepository.existsByName(request.getName())) {
            throw new RoleConflictDataException(
                    "El rol '%s' ya existe.".formatted(request.getName())
            );
        }
    }

    @Override
    public void validateExists(Long roleId) {
        if (!roleRepository.existsById(roleId)) {
            throw new RuntimeException(
                    "El rol con id %d no existe".formatted(roleId)
            );
        }
    }
}
