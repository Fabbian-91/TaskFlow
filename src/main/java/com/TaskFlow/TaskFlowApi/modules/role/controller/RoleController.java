package com.TaskFlow.TaskFlowApi.modules.role.controller;

import com.TaskFlow.TaskFlowApi.common.controller.CrudController;
import com.TaskFlow.TaskFlowApi.common.response.ApiResponse;
import com.TaskFlow.TaskFlowApi.modules.role.dto.request.RoleDtoRequestCreate;
import com.TaskFlow.TaskFlowApi.modules.role.dto.request.RoleDtoRequestUpdate;
import com.TaskFlow.TaskFlowApi.modules.role.dto.response.RoleDtoResponse;
import com.TaskFlow.TaskFlowApi.modules.role.service.contract.IRoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.Set;

@RestController
@RequestMapping("api/role")
@RequiredArgsConstructor
public class RoleController implements CrudController<
        RoleDtoRequestCreate,
        RoleDtoRequestUpdate,
        RoleDtoResponse,
        Long
        > {

    // Inyección de dependencias
    private final IRoleService service;

    @Override
    public ResponseEntity<ApiResponse<Set<RoleDtoResponse>>> getAll() {
        Set<RoleDtoResponse> response = service.getAll();

        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("200", "Datos de roles", response));
    }

    @Override
    public ResponseEntity<ApiResponse<RoleDtoResponse>> getById(Long id) {
        Optional<RoleDtoResponse> response = service.getById(id);

        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("200", "Rol encontrado", response.get()));
    }

    @Override
    public ResponseEntity<ApiResponse<RoleDtoResponse>> create(RoleDtoRequestCreate request) {
        Optional<RoleDtoResponse> response = service.create(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>("201", "Rol creado", response.get()));
    }

    @Override
    public ResponseEntity<ApiResponse<RoleDtoResponse>> update(
            Long id,
            RoleDtoRequestUpdate request
    ) {
        Optional<RoleDtoResponse> response = service.update(id, request);

        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("200", "Rol actualizado", response.get()));
    }

    @Override
    public ResponseEntity<ApiResponse<Void>> delete(Long id) {
        service.delete(id);

        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("200", "Rol eliminado exitosamente"));
    }
}