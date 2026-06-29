package com.TaskFlow.TaskFlowApi.modules.role.service.impl;

import com.TaskFlow.TaskFlowApi.modules.role.dto.request.RoleDtoRequestCreate;
import com.TaskFlow.TaskFlowApi.modules.role.dto.request.RoleDtoRequestUpdate;
import com.TaskFlow.TaskFlowApi.modules.role.dto.response.RoleDtoResponse;
import com.TaskFlow.TaskFlowApi.modules.role.entity.Role;
import com.TaskFlow.TaskFlowApi.modules.role.exception.RoleConflictDataException;
import com.TaskFlow.TaskFlowApi.modules.role.repository.IRoleRepository;
import com.TaskFlow.TaskFlowApi.modules.role.service.contract.IRoleService;
import com.TaskFlow.TaskFlowApi.modules.role.mapper.MapperRole;
import com.TaskFlow.TaskFlowApi.modules.role.validator.RoleValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements IRoleService {

    // Inyección de dependencias
    private final IRoleRepository _roleResporitory;
    private final RoleValidator _roleValidator;
    private final MapperRole _roleMapper;

    /**
     * Metodo para crear un role
     *
     * @param request
     * @return
     */
    @Override
    public Optional<RoleDtoResponse> create(RoleDtoRequestCreate request) {

        // Validar que el request venga con todos los campos requeridos y aplicar reglas de negocio
        _roleValidator.validateRequest(request);

        // Mapear el rol
        Role role = _roleMapper.toEntity(request);

        // Setear datos obligatorios
        role.setEnabled(true);
        role.setCreatedAt(LocalDateTime.now());
        role.setUpdatedAt(LocalDateTime.now());

        // Guardar el rol
        Role roleGuardado = _roleResporitory.save(role);

        // Retornar el rol guardado y mapeado
        return Optional.of(_roleMapper.toResponse(roleGuardado));
    }

    /**
     * Metodo para devolver todos los roles activos
     *
     * @return
     */
    @Override
    public Set<RoleDtoResponse> getAll() {

        // Devolver una lista de roles mapeados y filtrados por estado activo
        return _roleResporitory.findAll()
                .stream()
                .filter(Role::isEnabled)
                .map(_roleMapper::toResponse)
                .collect(Collectors.toSet());
    }

    /**
     * Metodo para devolver un role por su id
     *
     * @param id
     * @return
     */
    @Override
    public Optional<RoleDtoResponse> getById(Long id) {

        // Extraemos el role de la base de datos
        Role role = _roleValidator.getOrThrow(id);

        // Mapeamos el role
        RoleDtoResponse response = _roleMapper.toResponse(role);

        // Retornamos el optional no nulleable
        return Optional.of(response);
    }

    /**
     * Metodo para actualizar un role
     *
     * @param id
     * @param request
     * @return
     */
    @Override
    public Optional<RoleDtoResponse> update(Long id, RoleDtoRequestUpdate request) {

        // Validar que el request no venga nulo
        if (request == null) {
            throw new RoleConflictDataException(
                    "Para actualizar un rol todos los campos son requeridos."
            );
        }

        // Buscar el rol o lanzar excepción si no existe
        Role role = _roleValidator.getOrThrow(id);

        // Validar nombre requerido
        if (request.getName() == null || request.getName().isBlank()) {
            throw new RoleConflictDataException(
                    "El nombre del rol es requerido."
            );
        }

        // Validar que el nuevo nombre no esté en uso por otro rol
        if (!role.getName().equalsIgnoreCase(request.getName())
                && _roleResporitory.existsByName(request.getName())) {
            throw new RoleConflictDataException(
                    "El rol '%s' ya existe.".formatted(request.getName())
            );
        }

        // Actualizar datos
        role.setName(request.getName());
        role.setEnabled(true);
        role.setUpdatedAt(LocalDateTime.now());

        // Guardar rol actualizado
        Role roleActualizado = _roleResporitory.save(role);

        // Retornar respuesta mapeada
        return Optional.of(_roleMapper.toResponse(roleActualizado));
    }

    /**
     * Metodo para eliminar logicamente un role
     *
     * @param id
     * @return
     */
    @Override
    public boolean delete(Long id) {

        // Buscar el rol o lanzar excepción si no existe
        Role role = _roleValidator.getOrThrow(id);

        // Eliminado lógico
        role.setEnabled(false);
        role.setUpdatedAt(LocalDateTime.now());

        // Guardar cambios
        _roleResporitory.save(role);

        return true;
    }
}