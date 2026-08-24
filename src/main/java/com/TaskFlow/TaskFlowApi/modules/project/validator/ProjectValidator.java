package com.TaskFlow.TaskFlowApi.modules.project.validator;

import com.TaskFlow.TaskFlowApi.common.validator.IEntityValidator;
import com.TaskFlow.TaskFlowApi.modules.project.dto.request.ProjectDtoRequestCreate;
import com.TaskFlow.TaskFlowApi.modules.project.dto.request.ProjectDtoRequestUpdate;
import com.TaskFlow.TaskFlowApi.modules.project.entity.Project;
import com.TaskFlow.TaskFlowApi.modules.project.exception.ProjectConflictDataException;
import com.TaskFlow.TaskFlowApi.modules.project.exception.ProjectNotFoundException;
import com.TaskFlow.TaskFlowApi.modules.project.repository.IProjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/**
 * Centraliza las validaciones relacionadas con los proyectos.
 */
@Component
@RequiredArgsConstructor
public class ProjectValidator implements IEntityValidator<Project, ProjectDtoRequestCreate, Long> {

    private final IProjectRepository projectRepository;

    /**
     * Busca un proyecto por su identificador.
     *
     * @param projectId identificador del proyecto
     * @return proyecto encontrado
     * @throws IllegalArgumentException si el identificador es nulo
     * @throws ProjectNotFoundException si el proyecto no existe
     */
    @Override
    public Project getOrThrow(Long projectId) {
        validateId(projectId);

        return projectRepository.findById(projectId)
                .orElseThrow(() -> new ProjectNotFoundException(
                        "El proyecto con el id %d no existe."
                                .formatted(projectId)
                ));
    }

    /**
     * Valida que el proyecto se encuentre habilitado.
     *
     * @param project proyecto que se desea validar
     * @throws ProjectNotFoundException si el proyecto está eliminado lógicamente
     */
    public void validateEnabled(Project project) {
        if (!project.isEnable()) {
            throw new ProjectNotFoundException(
                    "El proyecto con el id %d se encuentra eliminado."
                            .formatted(project.getId())
            );
        }
    }

    /**
     * Valida la solicitud utilizada para crear un proyecto.
     *
     * @param request datos para crear el proyecto
     */
    @Override
    public void validateRequest(ProjectDtoRequestCreate request) {
        if (request == null) {
            throw new IllegalArgumentException(
                    "La solicitud para crear el proyecto no puede ser nula."
            );
        }

        validateNameForCreate(request.getName());

        if (request.getOwnerId() == null) {
            throw new IllegalArgumentException(
                    "El identificador del propietario es obligatorio."
            );
        }
    }

    /**
     * Valida la solicitud utilizada para actualizar un proyecto.
     *
     * @param projectId identificador del proyecto actual
     * @param request datos que se desean actualizar
     */
    public void validateUpdateRequest(
            Long projectId,
            ProjectDtoRequestUpdate request
    ) {
        validateId(projectId);

        if (request == null) {
            throw new IllegalArgumentException(
                    "La solicitud para actualizar el proyecto no puede ser nula."
            );
        }

        validateNameForUpdate(request.getName(), projectId);
    }

    /**
     * Valida que un proyecto exista.
     *
     * La implementación anterior tenía la condición invertida:
     * lanzaba la excepción cuando el proyecto sí existía.
     *
     * @param projectId identificador del proyecto
     */
    @Override
    public void validateExists(Long projectId) {
        getOrThrow(projectId);
    }

    /**
     * Valida el nombre durante la creación.
     */
    private void validateNameForCreate(String name) {
        String normalizedName = normalizeName(name);

        if (projectRepository.existsByNameIgnoreCase(normalizedName)) {
            throw new ProjectConflictDataException(
                    "Ya existe un proyecto con el nombre '%s'."
                            .formatted(normalizedName)
            );
        }
    }

    /**
     * Valida el nombre durante la actualización, excluyendo
     * al proyecto que se está modificando.
     */
    private void validateNameForUpdate(String name, Long projectId) {
        String normalizedName = normalizeName(name);

        if (projectRepository.existsByNameIgnoreCaseAndIdNot(
                normalizedName,
                projectId
        )) {
            throw new ProjectConflictDataException(
                    "Ya existe otro proyecto con el nombre '%s'."
                            .formatted(normalizedName)
            );
        }
    }

    /**
     * Comprueba y normaliza el nombre recibido.
     */
    private String normalizeName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                    "El nombre del proyecto es obligatorio."
            );
        }

        return name.trim();
    }

    /**
     * Comprueba que el identificador sea válido.
     */
    private void validateId(Long projectId) {
        if (projectId == null || projectId <= 0) {
            throw new IllegalArgumentException(
                    "El identificador del proyecto debe ser mayor que cero."
            );
        }
    }
}