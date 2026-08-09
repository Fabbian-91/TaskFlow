package com.TaskFlow.TaskFlowApi.modules.role.validator;

import com.TaskFlow.TaskFlowApi.common.validator.IEntityValidator;
import com.TaskFlow.TaskFlowApi.modules.role.dto.request.RoleDtoRequestCreate;
import com.TaskFlow.TaskFlowApi.modules.role.dto.request.RoleDtoRequestUpdate;
import com.TaskFlow.TaskFlowApi.modules.role.entity.Role;
import com.TaskFlow.TaskFlowApi.modules.role.exception.RoleConflictDataException;
import com.TaskFlow.TaskFlowApi.modules.role.exception.RoleNotFoundException;
import com.TaskFlow.TaskFlowApi.modules.role.repository.IRoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RoleValidator implements IEntityValidator<Role, RoleDtoRequestCreate, Long> {

    private final IRoleRepository roleRepository;

    /**
     * Método para obtener un rol por su identificador.
     *
     * @param roleId identificador del rol
     * @return rol encontrado
     */
    @Override
    public Role getOrThrow(Long roleId) {

        // Buscamos el rol y lanzamos una excepción si no existe.
        return roleRepository.findById(roleId)
                .orElseThrow(() -> new RoleNotFoundException(
                        "El rol con id %d no existe."
                                .formatted(roleId)
                ));
    }

    /**
     * Valida las reglas de negocio necesarias para crear un rol.
     *
     * Las validaciones de campos obligatorios, tamaño y formato
     * deben estar definidas en RoleDtoRequestCreate.
     *
     * @param request datos del rol
     */
    @Override
    public void validateRequest(RoleDtoRequestCreate request) {

        // Validamos que el nombre del rol no esté registrado.
        validateNameAvailable(request.getName());
    }

    /**
     * Valida las reglas de negocio necesarias para actualizar un rol.
     *
     * @param request datos que se desean actualizar
     * @param role    rol almacenado actualmente
     */
    public void validateUpdateRequest(
            RoleDtoRequestUpdate request,
            Role role
    ) {

        // Validamos que el nombre esté disponible para otro rol.
        validateNameAvailableForUpdate(
                request.getName(),
                role
        );
    }

    /**
     * Valida que un rol exista.
     *
     * @param roleId identificador del rol
     */
    @Override
    public void validateExists(Long roleId) {

        // Verificamos que el rol exista en la base de datos.
        if (!roleRepository.existsById(roleId)) {
            throw new RoleNotFoundException(
                    "El rol con id %d no existe."
                            .formatted(roleId)
            );
        }
    }

    /**
     * Valida que el nombre del rol esté disponible
     * al momento de crear un nuevo rol.
     *
     * @param name nombre del rol
     */
    private void validateNameAvailable(String name) {

        // Normalizamos el nombre antes de consultar.
        String normalizedName = normalizeName(name);

        // Validamos que no exista otro rol con el mismo nombre.
        if (roleRepository.existsByName(normalizedName)) {
            throw new RoleConflictDataException(
                    "El rol '%s' ya existe."
                            .formatted(normalizedName)
            );
        }
    }

    /**
     * Valida que el nombre del rol esté disponible
     * al momento de actualizar.
     *
     * @param newName nuevo nombre del rol
     * @param role    rol almacenado actualmente
     */
    private void validateNameAvailableForUpdate(
            String newName,
            Role role
    ) {

        // Normalizamos el nuevo nombre.
        String normalizedNewName = normalizeName(newName);

        // Normalizamos el nombre actualmente registrado.
        String normalizedCurrentName = normalizeName(
                role.getName()
        );

        // Verificamos si el nombre fue modificado.
        boolean nameChanged = !normalizedCurrentName.equalsIgnoreCase(
                normalizedNewName
        );

        // Si el nombre cambió, verificamos que esté disponible.
        if (nameChanged
                && roleRepository.existsByName(normalizedNewName)) {

            throw new RoleConflictDataException(
                    "El rol '%s' ya existe."
                            .formatted(normalizedNewName)
            );
        }
    }

    /**
     * Valida que un rol se encuentre habilitado.
     *
     * @param role rol encontrado
     */
    public void validateEnabled(Role role) {

        // Evitamos operar sobre roles eliminados lógicamente.
        if (!role.isEnabled()) {
            throw new RoleConflictDataException(
                    "El rol con id %d se encuentra deshabilitado."
                            .formatted(role.getId())
            );
        }
    }

    /**
     * Normaliza el nombre de un rol.
     *
     * @param name nombre recibido
     * @return nombre sin espacios laterales
     */
    private String normalizeName(String name) {
        return name.trim();
    }
}