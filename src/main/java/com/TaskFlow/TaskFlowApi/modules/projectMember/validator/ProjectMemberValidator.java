package com.TaskFlow.TaskFlowApi.modules.projectMember.validator;

import com.TaskFlow.TaskFlowApi.modules.project.entity.Project;
import com.TaskFlow.TaskFlowApi.modules.project.exception.ProjectNotFoundException;
import com.TaskFlow.TaskFlowApi.modules.project.repository.IProjectRepository;
import com.TaskFlow.TaskFlowApi.modules.projectMember.dto.request.ProjectMemberDtoRequestCreate;
import com.TaskFlow.TaskFlowApi.modules.projectMember.dto.request.ProjectMemberDtoRequestUpdate;
import com.TaskFlow.TaskFlowApi.modules.projectMember.entity.ProjectMember;
import com.TaskFlow.TaskFlowApi.modules.projectMember.exception.ProjectMemberConflictDataException;
import com.TaskFlow.TaskFlowApi.modules.projectMember.exception.ProjectMemberNotFoundException;
import com.TaskFlow.TaskFlowApi.modules.projectMember.repository.IProjectMemberRepository;
import com.TaskFlow.TaskFlowApi.modules.role.entity.Role;
import com.TaskFlow.TaskFlowApi.modules.role.exception.RoleNotFoundException;
import com.TaskFlow.TaskFlowApi.modules.role.repository.IRoleRepository;
import com.TaskFlow.TaskFlowApi.modules.user.entity.User;
import com.TaskFlow.TaskFlowApi.modules.user.exception.UserNotFoundException;
import com.TaskFlow.TaskFlowApi.modules.user.repository.IUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class ProjectMemberValidator {

    private final IProjectMemberRepository projectMemberRepository;
    private final IProjectRepository projectRepository;
    private final IUserRepository userRepository;
    private final IRoleRepository roleRepository;


    public ProjectMember validateExists(Long id) {

        return projectMemberRepository.findById(id)
                .orElseThrow(() ->
                        new ProjectMemberNotFoundException(
                                "No se encontró el miembro con id: " + id
                        )
                );
    }


    public ProjectMember validateMemberExists(
            Long projectId,
            Long userId
    ) {

        return projectMemberRepository
                .findByProjectIdAndUserId(projectId, userId)
                .orElseThrow(() ->
                        new ProjectMemberNotFoundException(
                                "El usuario con id " + userId +
                                        " no pertenece al proyecto con id " + projectId
                        )
                );
    }


    public Project validateProjectExists(Long projectId) {

        return projectRepository.findById(projectId)
                .orElseThrow(() ->
                        new ProjectNotFoundException(
                                "No se encontró el proyecto con id: " + projectId
                        )
                );
    }


    public User validateUserExists(Long userId) {

        return userRepository.findById(userId)
                .orElseThrow(() ->
                        new UserNotFoundException(
                                "No se encontró el usuario con id: " + userId
                        )
                );
    }


    public Role validateRoleExists(Long roleId) {

        return roleRepository.findById(roleId)
                .orElseThrow(() ->
                        new RoleNotFoundException(
                                "No se encontró el rol con id: " + roleId
                        )
                );
    }


    public Optional<ProjectMember> validateCreate(
            ProjectMemberDtoRequestCreate request
    ) {

        // Primero comprobamos que las relaciones sean válidas.
        validateProjectExists(request.getProjectId());
        validateUserExists(request.getUserId());
        validateRoleExists(request.getRoleId());

        Optional<ProjectMember> existingMember =
                projectMemberRepository.findByProjectIdAndUserId(
                        request.getProjectId(),
                        request.getUserId()
                );

        // Un miembro activo no puede agregarse dos veces.
        if (existingMember.isPresent()
                && existingMember.get().isEnabled()) {

            throw new ProjectMemberConflictDataException(
                    "El usuario ya pertenece a este proyecto"
            );
        }

        // Si existe pero está inactivo, el servicio podrá reactivarlo.
        return existingMember;
    }


    public void validateUpdate(
            ProjectMember projectMember,
            ProjectMemberDtoRequestUpdate request
    ) {

        // Un miembro inactivo no puede modificarse normalmente.
        if (!projectMember.isEnabled()) {

            throw new ProjectMemberConflictDataException(
                    "No se puede actualizar un miembro deshabilitado"
            );
        }

        // Si se quiere cambiar el rol, comprobamos que exista.
        if (request.getRoleId() != null) {
            validateRoleExists(request.getRoleId());
        }
    }


    public void validateRoleUpdate(
            ProjectMember projectMember,
            Long roleId
    ) {

        // No permitimos cambiar el rol de alguien que ya salió del proyecto.
        validateIsActive(projectMember);

        validateRoleExists(roleId);
    }


    public void validateRemove(ProjectMember projectMember) {

        // No tiene sentido remover dos veces al mismo miembro.
        if (!projectMember.isEnabled()) {

            throw new ProjectMemberConflictDataException(
                    "El miembro ya se encuentra deshabilitado"
            );
        }
    }


    public void validateIsActive(ProjectMember projectMember) {

        if (!projectMember.isEnabled()) {

            throw new ProjectMemberConflictDataException(
                    "El miembro del proyecto se encuentra deshabilitado"
            );
        }
    }
}