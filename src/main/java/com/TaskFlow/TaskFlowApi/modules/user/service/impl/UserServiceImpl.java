package com.TaskFlow.TaskFlowApi.modules.user.service.impl;

import com.TaskFlow.TaskFlowApi.modules.role.entity.Role;
import com.TaskFlow.TaskFlowApi.modules.role.validator.RoleValidator;
import com.TaskFlow.TaskFlowApi.modules.user.dto.request.UserDtoRequestCreate;
import com.TaskFlow.TaskFlowApi.modules.user.dto.request.UserDtoRequestUpdate;
import com.TaskFlow.TaskFlowApi.modules.user.dto.response.UserDtoResponse;
import com.TaskFlow.TaskFlowApi.modules.user.entity.User;
import com.TaskFlow.TaskFlowApi.modules.user.mapper.MapperUser;
import com.TaskFlow.TaskFlowApi.modules.user.repository.IUserRepository;
import com.TaskFlow.TaskFlowApi.modules.user.service.contract.IUserService;
import com.TaskFlow.TaskFlowApi.modules.user.validator.UserValidator;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements IUserService {

    // Repositorio de usuarios.
    private final IUserRepository _userRepository;

    // Mapper encargado de convertir DTO y entidad.
    private final MapperUser _mapperUser;

    // Validador de usuarios.
    private final UserValidator _userValidator;

    // Validador de roles.
    private final RoleValidator _roleValidator;

    /**
     * Método para crear un usuario.
     *
     * @param request datos del nuevo usuario
     * @return usuario creado
     */
    @Override
    @Transactional(rollbackOn = Exception.class)
    public UserDtoResponse create(UserDtoRequestCreate request) {

        // Validamos las reglas de negocio del usuario.
        _userValidator.validateRequest(request);

        // Obtenemos y validamos todos los roles enviados.
        Set<Role> roles = getRolesOrThrow(request.getRoleIds());

        // Normalizamos los datos recibidos.
        normalizeCreateRequest(request);

        // Mapeamos el DTO a la entidad User.
        User user = _mapperUser.toEntity(request);

        // Asignamos los roles al usuario.
        user.setRoles(roles);

        // Inicializamos la fecha actual.
        LocalDateTime now = LocalDateTime.now();

        // Asignamos los datos administrados por el sistema.
        user.setEnabled(true);
        user.setCreatedAt(now);
        user.setUpdatedAt(now);

        /*
         * Aquí deberías codificar la contraseña antes de guardarla.
         *
         * Ejemplo:
         *
         * user.setPassword(
         *     passwordEncoder.encode(request.getPassword())
         * );
         */

        // Guardamos el nuevo usuario.
        User savedUser = _userRepository.save(user);

        // Retornamos el usuario mapeado al DTO de respuesta.
        return _mapperUser.toResponse(savedUser);
    }

    /**
     * Método para listar todos los usuarios habilitados.
     *
     * @return conjunto de usuarios
     */
    @Override
    public Set<UserDtoResponse> getAll() {

        // Buscamos todos los usuarios.
        return _userRepository.findAll()
                .stream()

                // Solo retornamos usuarios habilitados.
                .filter(User::isEnabled)

                // Mapeamos cada usuario al DTO de respuesta.
                .map(_mapperUser::toResponse)

                // Convertimos el resultado en un conjunto.
                .collect(Collectors.toSet());
    }

    /**
     * Método para buscar un usuario por su identificador.
     *
     * @param id identificador del usuario
     * @return usuario encontrado
     */
    @Override
    public Optional<UserDtoResponse> getById(Long id) {

        // Buscamos el usuario y validamos que exista.
        User user = _userValidator.getOrThrow(id);

        // Validamos que el usuario se encuentre habilitado.
        validateUserEnabled(user);

        // Mapeamos el usuario al DTO de respuesta.
        UserDtoResponse response = _mapperUser.toResponse(user);

        // Retornamos el usuario.
        return Optional.of(response);
    }

    /**
     * Método para actualizar un usuario.
     *
     * @param id      identificador del usuario
     * @param request datos que se desean actualizar
     * @return usuario actualizado
     */
    @Override
    @Transactional(rollbackOn = Exception.class)
    public Optional<UserDtoResponse> update(
            Long id,
            UserDtoRequestUpdate request
    ) {

        // Buscamos el usuario y validamos que exista.
        User user = _userValidator.getOrThrow(id);

        // Validamos que el usuario se encuentre habilitado.
        validateUserEnabled(user);

        // Validamos las reglas de negocio de la actualización.
        _userValidator.validateUpdateRequest(request, user);

        // Normalizamos los datos recibidos.
        normalizeUpdateRequest(request);

        // Actualizamos los campos permitidos de la entidad.
        _mapperUser.updateEntity(request, user);

        // Validamos si se recibió una nueva lista de roles.
        if (request.getRoleIds() != null) {

            // Obtenemos y validamos los roles enviados.
            Set<Role> roles = getRolesOrThrow(
                    request.getRoleIds()
            );

            // Reemplazamos los roles actuales.
            user.setRoles(roles);
        }

        // Actualizamos la fecha de modificación.
        user.setUpdatedAt(LocalDateTime.now());

        // Guardamos el usuario actualizado.
        User savedUser = _userRepository.save(user);

        // Mapeamos el usuario al DTO de respuesta.
        UserDtoResponse response = _mapperUser.toResponse(savedUser);

        // Retornamos el usuario actualizado.
        return Optional.of(response);
    }

    /**
     * Método para eliminar lógicamente un usuario.
     *
     * @param id identificador del usuario
     * @return true cuando el usuario fue deshabilitado
     */
    @Override
    @Transactional(rollbackOn = Exception.class)
    public boolean delete(Long id) {

        // Buscamos el usuario y validamos que exista.
        User user = _userValidator.getOrThrow(id);

        // Evitamos eliminar nuevamente un usuario deshabilitado.
        validateUserEnabled(user);

        // Realizamos el eliminado lógico.
        user.setEnabled(false);

        // Actualizamos la fecha de modificación.
        user.setUpdatedAt(LocalDateTime.now());

        // Guardamos los cambios.
        _userRepository.save(user);

        // Confirmamos la operación.
        return true;
    }

    /**
     * Obtiene y valida los roles enviados.
     *
     * @param roleIds identificadores de los roles
     * @return roles encontrados
     */
    private Set<Role> getRolesOrThrow(Set<Long> roleIds) {

        // Buscamos cada rol por su identificador.
        return roleIds.stream()
                .map(_roleValidator::getOrThrow)
                .collect(Collectors.toSet());
    }

    /**
     * Normaliza los datos de creación del usuario.
     *
     * @param request datos recibidos
     */
    private void normalizeCreateRequest(
            UserDtoRequestCreate request
    ) {

        // Eliminamos espacios laterales del nombre.
        request.setName(request.getName().trim());

        // Normalizamos el correo electrónico.
        request.setEmail(
                request.getEmail()
                        .trim()
                        .toLowerCase()
        );
    }

    /**
     * Normaliza los datos de actualización del usuario.
     *
     * @param request datos recibidos
     */
    private void normalizeUpdateRequest(
            UserDtoRequestUpdate request
    ) {

        // Normalizamos el nombre cuando fue enviado.
        if (request.getName() != null) {
            request.setName(request.getName().trim());
        }

        // Normalizamos el correo cuando fue enviado.
        if (request.getEmail() != null) {
            request.setEmail(
                    request.getEmail()
                            .trim()
                            .toLowerCase()
            );
        }
    }

    /**
     * Valida que el usuario se encuentre habilitado.
     *
     * @param user usuario encontrado
     */
    private void validateUserEnabled(User user) {

        // No permitimos operar con usuarios eliminados lógicamente.
        if (!user.isEnabled()) {
            throw new IllegalStateException(
                    "El usuario con id %d se encuentra deshabilitado."
                            .formatted(user.getId())
            );
        }
    }
}