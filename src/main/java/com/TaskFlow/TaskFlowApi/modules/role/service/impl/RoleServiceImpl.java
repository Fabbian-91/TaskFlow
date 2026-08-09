package com.TaskFlow.TaskFlowApi.modules.role.service.impl;

import com.TaskFlow.TaskFlowApi.modules.role.dto.request.RoleDtoRequestCreate;
import com.TaskFlow.TaskFlowApi.modules.role.dto.request.RoleDtoRequestUpdate;
import com.TaskFlow.TaskFlowApi.modules.role.dto.response.RoleDtoResponse;
import com.TaskFlow.TaskFlowApi.modules.role.entity.Role;
import com.TaskFlow.TaskFlowApi.modules.role.repository.IRoleRepository;
import com.TaskFlow.TaskFlowApi.modules.role.service.contract.IRoleService;
import com.TaskFlow.TaskFlowApi.modules.role.mapper.MapperRole;
import com.TaskFlow.TaskFlowApi.modules.role.validator.RoleValidator;
import jakarta.transaction.RollbackException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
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
     * Método para crear un role.
     *
     * @param request datos del nuevo rol
     * @return rol creado
     */
    @Override
    @Transactional(rollbackOn = Exception.class)
    public RoleDtoResponse create(RoleDtoRequestCreate request) {

        // Validar las reglas de negocio para crear el rol.
        _roleValidator.validateRequest(request);

        // Normalizar los datos recibidos.
        normalizeCreateRequest(request);

        // Mapear el rol.
        Role role = _roleMapper.toEntity(request);

        // Inicializar la fecha actual.
        LocalDateTime now = LocalDateTime.now();

        // Setear los datos administrados por el sistema.
        role.setEnabled(true);
        role.setCreatedAt(now);
        role.setUpdatedAt(now);

        // Guardar el rol.
        Role roleSaved = _roleResporitory.save(role);

        // Retornar el rol guardado y mapeado.
        return _roleMapper.toResponse(roleSaved);
    }

    /**
     * Método para devolver todos los roles activos.
     *
     * @return conjunto de roles activos
     */
    @Override
    public Set<RoleDtoResponse> getAll() {

        // Devolver una lista de roles mapeados y filtrados por estado activo.
        return _roleResporitory.findAll()
                .stream()

                // Filtramos únicamente los roles habilitados.
                .filter(Role::isEnabled)

                // Mapeamos cada rol al DTO de respuesta.
                .map(_roleMapper::toResponse)

                // Convertimos el resultado en un conjunto.
                .collect(Collectors.toSet());
    }

    /**
     * Método para devolver un role por su id.
     *
     * @param id identificador del rol
     * @return rol encontrado
     */
    @Override
    public Optional<RoleDtoResponse> getById(Long id) {

        // Extraemos el role de la base de datos.
        Role role = _roleValidator.getOrThrow(id);

        // Validamos que el rol se encuentre habilitado.
        _roleValidator.validateEnabled(role);

        // Mapeamos el role.
        RoleDtoResponse response = _roleMapper.toResponse(role);

        // Retornamos el optional no nulleable.
        return Optional.of(response);
    }

    /**
     * Método para actualizar un role.
     *
     * @param id      identificador del rol
     * @param request datos que se desean actualizar
     * @return rol actualizado
     */
    @Override
    @Transactional(rollbackOn = Exception.class)
    public Optional<RoleDtoResponse> update(
            Long id,
            RoleDtoRequestUpdate request
    ) {

        // Buscar el rol o lanzar excepción si no existe.
        Role role = _roleValidator.getOrThrow(id);

        // Validar que el rol se encuentre habilitado.
        _roleValidator.validateEnabled(role);

        // Validar las reglas de negocio para actualizar el rol.
        _roleValidator.validateUpdateRequest(request, role);

        // Normalizar los datos recibidos.
        normalizeUpdateRequest(request);

        // Actualizar el nombre del rol.
        role.setName(request.getName());

        // Actualizar la fecha de modificación.
        role.setUpdatedAt(LocalDateTime.now());

        // Guardar rol actualizado.
        Role roleActualizado = _roleResporitory.save(role);

        // Retornar respuesta mapeada.
        return Optional.of(
                _roleMapper.toResponse(roleActualizado)
        );
    }

    /**
     * Método para eliminar lógicamente un role.
     *
     * @param id identificador del rol
     * @return true cuando el rol fue deshabilitado
     */
    @Override
    @Transactional(rollbackOn = Exception.class)
    public boolean delete(Long id) {

        // Buscar el rol o lanzar excepción si no existe.
        Role role = _roleValidator.getOrThrow(id);

        // Validar que el rol se encuentre habilitado.
        _roleValidator.validateEnabled(role);

        // Realizar el eliminado lógico.
        role.setEnabled(false);

        // Actualizar la fecha de modificación.
        role.setUpdatedAt(LocalDateTime.now());

        // Guardar cambios.
        _roleResporitory.save(role);

        // Confirmar la operación.
        return true;
    }

    /**
     * Normaliza los datos recibidos para crear un rol.
     *
     * @param request datos recibidos
     */
    private void normalizeCreateRequest(
            RoleDtoRequestCreate request
    ) {

        // Eliminamos espacios laterales del nombre.
        request.setName(
                request.getName().trim()
        );
    }

    /**
     * Normaliza los datos recibidos para actualizar un rol.
     *
     * @param request datos recibidos
     */
    private void normalizeUpdateRequest(
            RoleDtoRequestUpdate request
    ) {

        // Eliminamos espacios laterales del nombre.
        request.setName(
                request.getName().trim()
        );
    }
}