package com.TaskFlow.TaskFlowApi.modules.projectMember.controller;

import com.TaskFlow.TaskFlowApi.common.response.ApiResponse;
import com.TaskFlow.TaskFlowApi.modules.projectMember.dto.request.ProjectMemberDtoRequestCreate;
import com.TaskFlow.TaskFlowApi.modules.projectMember.dto.request.ProjectMemberDtoRequestUpdate;
import com.TaskFlow.TaskFlowApi.modules.projectMember.dto.response.ProjectMemberDtoResponse;
import com.TaskFlow.TaskFlowApi.modules.projectMember.entity.ProjectMember;
import com.TaskFlow.TaskFlowApi.modules.projectMember.mapper.MapperProjectMember;
import com.TaskFlow.TaskFlowApi.modules.projectMember.service.contract.IProjectMemberService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("api/projects/{projectId}/members")
public class ProjectMemberController {

    private final IProjectMemberService _projectMemberService;
    private final MapperProjectMember _mapperProjectMember;


    @PostMapping
    public ResponseEntity<ApiResponse<ProjectMemberDtoResponse>> create(
            @PathVariable Long projectId,
            @Valid @RequestBody ProjectMemberDtoRequestCreate request
    ) {

        // El proyecto se toma desde la ruta.
        request.setProjectId(projectId);

        ProjectMemberDtoResponse response =
                _projectMemberService.create(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(
                        "201",
                        "Miembro agregado al proyecto correctamente.",
                        response
                ));
    }


    @GetMapping
    public ResponseEntity<ApiResponse<List<ProjectMemberDtoResponse>>> getMembersByProject(
            @PathVariable Long projectId
    ) {

        List<ProjectMemberDtoResponse> responses =
                _projectMemberService.getMembersByProject(projectId)
                        .stream()
                        .map(_mapperProjectMember::toResponse)
                        .toList();

        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>(
                        "200",
                        "Miembros del proyecto.",
                        responses
                ));
    }


    @GetMapping("/active")
    public ResponseEntity<ApiResponse<List<ProjectMemberDtoResponse>>> getActiveMembersByProject(
            @PathVariable Long projectId
    ) {

        List<ProjectMemberDtoResponse> responses =
                _projectMemberService.getActiveMembersByProject(projectId)
                        .stream()
                        .map(_mapperProjectMember::toResponse)
                        .toList();

        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>(
                        "200",
                        "Miembros activos del proyecto.",
                        responses
                ));
    }


    @GetMapping("/{userId}")
    public ResponseEntity<ApiResponse<ProjectMemberDtoResponse>> getMember(
            @PathVariable Long projectId,
            @PathVariable Long userId
    ) {

        ProjectMember projectMember =
                _projectMemberService.getMember(
                        projectId,
                        userId
                );

        ProjectMemberDtoResponse response =
                _mapperProjectMember.toResponse(projectMember);

        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>(
                        "200",
                        "Datos del miembro del proyecto.",
                        response
                ));
    }


    @PatchMapping("/{userId}")
    public ResponseEntity<ApiResponse<ProjectMemberDtoResponse>> update(
            @PathVariable Long projectId,
            @PathVariable Long userId,
            @Valid @RequestBody ProjectMemberDtoRequestUpdate request
    ) {

        // Buscamos primero el registro que une al usuario con el proyecto.
        ProjectMember projectMember =
                _projectMemberService.getMember(
                        projectId,
                        userId
                );

        ProjectMemberDtoResponse response =
                _projectMemberService.update(
                        projectMember.getId(),
                        request
                );

        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>(
                        "200",
                        "Miembro del proyecto actualizado correctamente.",
                        response
                ));
    }


    @PatchMapping("/{userId}/role/{roleId}")
    public ResponseEntity<ApiResponse<ProjectMemberDtoResponse>> updateRole(
            @PathVariable Long projectId,
            @PathVariable Long userId,
            @PathVariable Long roleId
    ) {

        ProjectMember projectMember =
                _projectMemberService.updateMemberRole(
                        projectId,
                        userId,
                        roleId
                );

        ProjectMemberDtoResponse response =
                _mapperProjectMember.toResponse(projectMember);

        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>(
                        "200",
                        "Rol del miembro actualizado correctamente.",
                        response
                ));
    }


    @DeleteMapping("/{userId}")
    public ResponseEntity<ApiResponse<Void>> removeMember(
            @PathVariable Long projectId,
            @PathVariable Long userId
    ) {

        _projectMemberService.removeMember(
                projectId,
                userId
        );

        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>(
                        "200",
                        "Miembro eliminado del proyecto correctamente."
                ));
    }
}