package com.TaskFlow.TaskFlowApi.modules.user.validator;

import com.TaskFlow.TaskFlowApi.common.validator.IEntityValidator;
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
public class UserValidator
        implements IEntityValidator<User, UserDtoRequestCreate, Long> {

    // Inyección de dependencias del repositorio de usuarios.
    private final IUserRepository userRepository;

    /**
     * Busca un usuario por su identificador.
     *
     * @param userId identificador del usuario
     * @return usuario encontrado
     */
    @Override
    public User getOrThrow(Long userId) {

        // Buscamos el usuario y lanzamos una excepción si no existe.
        return userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(
                        "El usuario con id %d no existe."
                                .formatted(userId)
                ));
    }

    /**
     * Valida las reglas de negocio necesarias para crear un usuario.
     *
     * Las validaciones de formato, campos obligatorios y tamaños
     * se encuentran en UserDtoRequestCreate.
     *
     * @param request información del usuario
     */
    @Override
    public void validateRequest(UserDtoRequestCreate request) {

        // Validamos que el correo electrónico no esté registrado.
        validateEmailAvailable(request.getEmail());
    }

    /**
     * Valida las reglas de negocio para actualizar un usuario.
     *
     * @param request    información que se desea actualizar
     * @param actualUser usuario almacenado actualmente
     */
    public void validateUpdateRequest(
            UserDtoRequestUpdate request,
            User actualUser
    ) {

        // Validamos si el correo fue modificado y si está disponible.
        validateEmailAvailableForUpdate(
                request.getEmail(),
                actualUser
        );
    }

    /**
     * Valida que un usuario exista.
     *
     * @param userId identificador del usuario
     */
    @Override
    public void validateExists(Long userId) {

        // Verificamos la existencia del usuario.
        if (!userRepository.existsById(userId)) {
            throw new UserNotFoundException(
                    "El usuario con id %d no existe."
                            .formatted(userId)
            );
        }
    }

    /**
     * Valida que el correo electrónico esté disponible
     * al momento de crear un usuario.
     *
     * @param email correo electrónico recibido
     */
    private void validateEmailAvailable(String email) {

        // Normalizamos el correo antes de consultar.
        String normalizedEmail = normalizeEmail(email);

        // Verificamos que el correo no esté registrado.
        if (userRepository.existsByEmail(normalizedEmail)) {
            throw new UserConflictDataException(
                    "El correo '%s' ya está registrado."
                            .formatted(normalizedEmail)
            );
        }
    }

    /**
     * Valida que el correo electrónico esté disponible
     * al momento de actualizar un usuario.
     *
     * @param newEmail   correo recibido en la actualización
     * @param actualUser usuario almacenado actualmente
     */
    private void validateEmailAvailableForUpdate(
            String newEmail,
            User actualUser
    ) {

        // Normalizamos el correo nuevo.
        String normalizedNewEmail = normalizeEmail(newEmail);

        // Normalizamos el correo actualmente registrado.
        String normalizedCurrentEmail = normalizeEmail(
                actualUser.getEmail()
        );

        // Comprobamos si el correo fue modificado.
        boolean emailChanged = !normalizedCurrentEmail.equalsIgnoreCase(
                normalizedNewEmail
        );

        // Si cambió, validamos que no esté siendo usado por otro usuario.
        if (emailChanged
                && userRepository.existsByEmail(
                normalizedNewEmail
        )) {

            throw new UserConflictDataException(
                    "El correo '%s' ya está registrado."
                            .formatted(normalizedNewEmail)
            );
        }
    }

    /**
     * Normaliza el correo electrónico.
     *
     * @param email correo electrónico
     * @return correo sin espacios laterales y en minúsculas
     */
    private String normalizeEmail(String email) {
        return email.trim().toLowerCase();
    }
}