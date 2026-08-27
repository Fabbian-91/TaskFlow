package com.TaskFlow.TaskFlowApi.modules.projectMember.service.impl;

import com.TaskFlow.TaskFlowApi.modules.project.entity.Project;
import com.TaskFlow.TaskFlowApi.modules.projectMember.dto.request.ProjectMemberDtoRequestCreate;
import com.TaskFlow.TaskFlowApi.modules.projectMember.dto.request.ProjectMemberDtoRequestUpdate;
import com.TaskFlow.TaskFlowApi.modules.projectMember.dto.response.ProjectMemberDtoResponse;
import com.TaskFlow.TaskFlowApi.modules.projectMember.entity.ProjectMember;
import com.TaskFlow.TaskFlowApi.modules.projectMember.mapper.MapperProjectMember;
import com.TaskFlow.TaskFlowApi.modules.projectMember.repository.IProjectMemberRepository;
import com.TaskFlow.TaskFlowApi.modules.projectMember.service.contract.IProjectMemberService;
import com.TaskFlow.TaskFlowApi.modules.projectMember.validator.ProjectMemberValidator;
import com.TaskFlow.TaskFlowApi.modules.role.entity.Role;
import com.TaskFlow.TaskFlowApi.modules.user.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProjectMemberServiceImpl implements IProjectMemberService {

    private final IProjectMemberRepository projectMemberRepository;
    private final MapperProjectMember mapperProjectMember;
    private final ProjectMemberValidator projectMemberValidator;


    @Override
    @Transactional
    public ProjectMemberDtoResponse create(
            ProjectMemberDtoRequestCreate request
    ) {

        Optional<ProjectMember> existingMember =
                projectMemberValidator.validateCreate(request);

        Role role =
                projectMemberValidator.validateRoleExists(
                        request.getRoleId()
                );

        // Si ya estuvo en el proyecto, reutilizamos el registro.
        if (existingMember.isPresent()) {

            ProjectMember projectMember =
                    existingMember.get();

            projectMember.setRole(role);
            projectMember.setEnabled(true);
            projectMember.setUpdatedAt(LocalDateTime.now());

            ProjectMember savedMember =
                    projectMemberRepository.save(projectMember);

            return mapperProjectMember.toResponse(savedMember);
        }

        Project project =
                projectMemberValidator.validateProjectExists(
                        request.getProjectId()
                );

        User user =
                projectMemberValidator.validateUserExists(
                        request.getUserId()
                );

        ProjectMember projectMember =
                mapperProjectMember.toEntity(request);

        projectMember.setProject(project);
        projectMember.setUser(user);
        projectMember.setRole(role);
        projectMember.setCreatedAt(LocalDateTime.now());
        projectMember.setUpdatedAt(null);
        projectMember.setEnabled(true);

        ProjectMember savedMember =
                projectMemberRepository.save(projectMember);

        return mapperProjectMember.toResponse(savedMember);
    }


    @Override
    @Transactional(readOnly = true)
    public ProjectMemberDtoResponse getById(Long id) {

        ProjectMember projectMember =
                projectMemberValidator.validateExists(id);

        return mapperProjectMember.toResponse(projectMember);
    }


    @Override
    @Transactional(readOnly = true)
    public Set<ProjectMemberDtoResponse> getAll() {

        return projectMemberRepository.findAll()
                .stream()
                .map(mapperProjectMember::toResponse)
                .collect(Collectors.toSet());
    }


    @Override
    @Transactional
    public ProjectMemberDtoResponse update(
            Long id,
            ProjectMemberDtoRequestUpdate request
    ) {

        ProjectMember projectMember =
                projectMemberValidator.validateExists(id);

        // Validamos el cambio antes de modificar la entidad.
        projectMemberValidator.validateUpdate(
                projectMember,
                request
        );

        mapperProjectMember.updateEntity(
                request,
                projectMember
        );

        // El rol necesita buscarse antes de asignarlo.
        if (request.getRoleId() != null) {

            Role role =
                    projectMemberValidator.validateRoleExists(
                            request.getRoleId()
                    );

            projectMember.setRole(role);
        }

        projectMember.setUpdatedAt(LocalDateTime.now());

        ProjectMember updatedMember =
                projectMemberRepository.save(projectMember);

        return mapperProjectMember.toResponse(updatedMember);
    }


    @Override
    @Transactional
    public boolean delete(Long id) {

        ProjectMember projectMember =
                projectMemberValidator.validateExists(id);

        projectMemberValidator.validateRemove(projectMember);

        // Mantenemos el registro y solo lo deshabilitamos.
        projectMember.setEnabled(false);
        projectMember.setUpdatedAt(LocalDateTime.now());

        projectMemberRepository.save(projectMember);
        return true;
    }


    @Override
    @Transactional
    public ProjectMember addMember(
            Long projectId,
            Long userId,
            Long roleId
    ) {

        ProjectMemberDtoRequestCreate request =
                new ProjectMemberDtoRequestCreate(
                        projectId,
                        userId,
                        roleId
                );

        Optional<ProjectMember> existingMember =
                projectMemberValidator.validateCreate(request);

        Role role =
                projectMemberValidator.validateRoleExists(roleId);

        // Si ya existía pero estaba inactivo, lo reactivamos.
        if (existingMember.isPresent()) {

            ProjectMember projectMember =
                    existingMember.get();

            projectMember.setRole(role);
            projectMember.setEnabled(true);
            projectMember.setUpdatedAt(LocalDateTime.now());

            return projectMemberRepository.save(projectMember);
        }

        Project project =
                projectMemberValidator.validateProjectExists(projectId);

        User user =
                projectMemberValidator.validateUserExists(userId);

        ProjectMember projectMember = new ProjectMember();

        projectMember.setProject(project);
        projectMember.setUser(user);
        projectMember.setRole(role);
        projectMember.setCreatedAt(LocalDateTime.now());
        projectMember.setUpdatedAt(null);
        projectMember.setEnabled(true);

        return projectMemberRepository.save(projectMember);
    }


    @Override
    @Transactional(readOnly = true)
    public ProjectMember getMember(
            Long projectId,
            Long userId
    ) {

        return projectMemberValidator.validateMemberExists(
                projectId,
                userId
        );
    }


    @Override
    @Transactional(readOnly = true)
    public List<ProjectMember> getMembersByProject(
            Long projectId
    ) {

        // No buscamos miembros de un proyecto que no existe.
        projectMemberValidator.validateProjectExists(projectId);

        return projectMemberRepository.findAllByProjectId(
                projectId
        );
    }


    @Override
    @Transactional(readOnly = true)
    public List<ProjectMember> getActiveMembersByProject(
            Long projectId
    ) {

        projectMemberValidator.validateProjectExists(projectId);

        return projectMemberRepository
                .findAllByProjectIdAndEnabledTrue(projectId);
    }


    @Override
    @Transactional
    public ProjectMember updateMemberRole(
            Long projectId,
            Long userId,
            Long roleId
    ) {

        ProjectMember projectMember =
                projectMemberValidator.validateMemberExists(
                        projectId,
                        userId
                );

        // Solo un miembro activo puede cambiar de rol.
        projectMemberValidator.validateRoleUpdate(
                projectMember,
                roleId
        );

        Role role =
                projectMemberValidator.validateRoleExists(roleId);

        projectMember.setRole(role);
        projectMember.setUpdatedAt(LocalDateTime.now());

        return projectMemberRepository.save(projectMember);
    }


    @Override
    @Transactional
    public void removeMember(
            Long projectId,
            Long userId
    ) {

        ProjectMember projectMember =
                projectMemberValidator.validateMemberExists(
                        projectId,
                        userId
                );

        projectMemberValidator.validateRemove(projectMember);

        // Lo sacamos del proyecto sin borrar su historial.
        projectMember.setEnabled(false);
        projectMember.setUpdatedAt(LocalDateTime.now());

        projectMemberRepository.save(projectMember);
    }
}