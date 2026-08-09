package com.TaskFlow.TaskFlowApi.modules.project.service.impl;

import com.TaskFlow.TaskFlowApi.modules.project.dto.request.ProjectDtoRequestCreate;
import com.TaskFlow.TaskFlowApi.modules.project.dto.request.ProjectDtoRequestUpdate;
import com.TaskFlow.TaskFlowApi.modules.project.dto.response.ProjectDtoResponse;
import com.TaskFlow.TaskFlowApi.modules.project.entity.Project;
import com.TaskFlow.TaskFlowApi.modules.project.mapper.MapperProject;
import com.TaskFlow.TaskFlowApi.modules.project.repository.IProjectRepository;
import com.TaskFlow.TaskFlowApi.modules.project.service.contract.IProjectService;
import com.TaskFlow.TaskFlowApi.modules.project.validator.ProjectValidator;
import com.TaskFlow.TaskFlowApi.modules.user.entity.User;
import com.TaskFlow.TaskFlowApi.modules.user.validator.UserValidator;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.LinkedHashSet;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Implementación de los casos de uso relacionados con Project.
 */
@Service
@RequiredArgsConstructor
public class ProjectServiceImpl implements IProjectService {

    private final IProjectRepository _projectRepository;
    private final MapperProject _projectMapper;
    private final ProjectValidator _projectValidator;
    private final UserValidator _userValidator;

    /**
     * Crea un proyecto nuevo.
     *
     * @param request datos del proyecto
     * @return proyecto creado
     */
    @Override
    @Transactional
    public ProjectDtoResponse create(ProjectDtoRequestCreate request) {

        // Valida la solicitud y verifica que el nombre esté disponible.
        _projectValidator.validateRequest(request);

        // Obtiene el usuario propietario del proyecto.
        User owner = _userValidator.getOrThrow(
                request.getOwnerId()
        );

        // Convierte el DTO de creación en una entidad.
        Project project = _projectMapper.toEntity(request);

        // Obtiene la fecha y hora actual.
        LocalDateTime now = LocalDateTime.now();

        // Asigna los datos controlados por el sistema.
        project.setOwner(owner);
        project.setName(request.getName().trim());
        project.setCreatedAt(now);
        project.setUpdateAt(now);
        project.setEnable(true);

        // Guarda el proyecto en la base de datos.
        Project createdProject = _projectRepository.save(project);

        // Convierte la entidad guardada en un DTO de respuesta.
        return  _projectMapper.toResponse(createdProject);
    }

    /**
     * Devuelve todos los proyectos activos.
     *
     * @return conjunto de proyectos activos
     */
    @Override
    @Transactional
    public Set<ProjectDtoResponse> getAll() {

        return _projectRepository.findAll()
                .stream()

                // Excluye los proyectos eliminados lógicamente.
                .filter(Project::isEnable)

                // Convierte cada entidad en un DTO de respuesta.
                .map(_projectMapper::toResponse)

                // Conserva el orden de los resultados y evita duplicados.
                .collect(Collectors.toCollection(LinkedHashSet::new));
    }

    /**
     * Busca un proyecto activo por su identificador.
     *
     * @param id identificador del proyecto
     * @return proyecto encontrado
     */
    @Override
    @Transactional
    public Optional<ProjectDtoResponse> getById(Long id) {

        // Obtiene el proyecto o lanza una excepción si no existe.
        Project project = _projectValidator.getOrThrow(id);

        // Un proyecto deshabilitado se considera eliminado.
        if (!project.isEnable()) {
            return Optional.empty();
        }

        // Convierte el proyecto encontrado en un DTO de respuesta.
        ProjectDtoResponse response =
                _projectMapper.toResponse(project);

        return Optional.of(response);
    }

    /**
     * Actualiza los datos editables de un proyecto.
     *
     * @param id identificador del proyecto
     * @param request nuevos datos del proyecto
     * @return proyecto actualizado
     */
    @Override
    @Transactional
    public Optional<ProjectDtoResponse> update(
            Long id,
            ProjectDtoRequestUpdate request
    ) {

        // Valida la solicitud y verifica que el nombre esté disponible.
        _projectValidator.validateUpdateRequest(id, request);

        // Obtiene el proyecto que se desea actualizar.
        Project project = _projectValidator.getOrThrow(id);

        // No permite actualizar un proyecto eliminado lógicamente.
        if (!project.isEnable()) {
            return Optional.empty();
        }

        // Actualiza el nombre normalizado.
        project.setName(
                request.getName().trim()
        );

        // Actualiza la descripción.
        project.setDescription(
                request.getDescription() == null
                        ? null
                        : request.getDescription().trim()
        );

        // Actualiza la fecha de modificación.
        project.setUpdateAt(LocalDateTime.now());

        //Validamos que usario exista
        _userValidator.validateExists(request.getOwnerId());

        //obtenemos el usuario
        User user=_userValidator.getOrThrow(request.getOwnerId());

        //Actualizamos el nuevo usuario
        project.setOwner(user);

        // Guarda los cambios realizados.
        Project updatedProject =
                _projectRepository.save(project);

        // Convierte la entidad actualizada en un DTO de respuesta.
        ProjectDtoResponse response =
                _projectMapper.toResponse(updatedProject);

        return Optional.of(response);
    }

    /**
     * Realiza la eliminación lógica de un proyecto.
     *
     * @param id identificador del proyecto
     * @return true si fue eliminado; false si ya estaba eliminado
     */
    @Override
    @Transactional
    public boolean delete(Long id) {

        // Obtiene el proyecto o lanza una excepción si no existe.
        Project project = _projectValidator.getOrThrow(id);

        // Si ya está deshabilitado, no se vuelve a eliminar.
        if (!project.isEnable()) {
            return false;
        }

        // Deshabilita el proyecto.
        project.setEnable(false);

        // Actualiza la fecha de modificación.
        project.setUpdateAt(LocalDateTime.now());

        // Guarda la eliminación lógica.
        _projectRepository.save(project);

        return true;
    }
}

