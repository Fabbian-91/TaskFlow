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
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor // Generar inyección con todos los atributos final automaticamente
public class UserServiceImpl implements IUserService {

    // Inyección de dependencias
    private final IUserRepository _userRepository;
    private final UserValidator _userValidator;
    private final RoleValidator _roleValidator;
    private final MapperUser _mapperUser;

    /**
     * Metodo para crear un usuario
     *
     * @param request
     * @return
     */
    @Override
    public Optional<UserDtoResponse> create(UserDtoRequestCreate request) {

        // Validamos el request
        _userValidator.validateRequest(request);

        // Validamos si existe un rol
        Role role = _roleValidator.getOrThrow(request.getRoleId());

        // Mapeamos usuario
        User user = _mapperUser.toEntity(request);

        // Seteamos los datos de la entidad
        user.setRoles(Set.of(role));
        user.setEnabled(true);
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());

        // Guardamos la entidad
        User userSaved = _userRepository.save(user);

        // Retornamos la entidad mapeada
        return Optional.of(_mapperUser.toResponse(userSaved));
    }

    /**
     * Metodo para listar todos los usuarios
     *
     * @return
     */
    @Override
    public Set<UserDtoResponse> getAll() {
        return _userRepository.findAll()
                .stream()
                .filter(User::isEnabled)
                .map(_mapperUser::toResponse)
                .collect(Collectors.toSet());
    }

    /**
     * Metodo para buscar un usuario por id
     *
     * @param id
     * @return
     */
    @Override
    public Optional<UserDtoResponse> getById(Long id) {

        // Traemos el usuario y lo validamos
        User user = _userValidator.getOrThrow(id);

        // Mapeamos el usuario
        UserDtoResponse response = _mapperUser.toResponse(user);

        // Retornamos el usuario
        return Optional.of(response);
    }

    /**
     * Metodo para actualizar un usuario
     *
     * @param id
     * @param request
     * @return
     */
    @Override
    public Optional<UserDtoResponse> update(Long id, UserDtoRequestUpdate request) {

        // Traemos el usuario y lo validamos
        User user = _userValidator.getOrThrow(id);

        // Validamos el request y reglas de negocio
        _userValidator.validateUpdateRequest(request, user);

        // Validamos si existe el rol
        Role role = _roleValidator.getOrThrow(request.getRoleId());

        // Seteamos los campos necesarios de la entidad
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setRoles(Set.of(role));
        user.setEnabled(true);
        user.setUpdatedAt(LocalDateTime.now());

        // Guardamos la entidad
        User userUpdated = _userRepository.save(user);

        // Mapeamos la entidad
        UserDtoResponse response = _mapperUser.toResponse(userUpdated);

        // Retornamos el response
        return Optional.of(response);
    }

    /**
     * Metodo para eliminar logicamente un usuario
     *
     * @param id
     * @return
     */
    @Override
    public boolean delete(Long id) {

        // Traemos el usuario y lo validamos
        User user = _userValidator.getOrThrow(id);

        // Eliminado lógico
        user.setEnabled(false);
        user.setUpdatedAt(LocalDateTime.now());

        // Guardamos cambios
        _userRepository.save(user);

        return true;
    }
}