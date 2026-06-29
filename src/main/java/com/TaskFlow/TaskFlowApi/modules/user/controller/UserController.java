package com.TaskFlow.TaskFlowApi.modules.user.controller;

import com.TaskFlow.TaskFlowApi.common.controller.CrudController;
import com.TaskFlow.TaskFlowApi.common.response.ApiResponse;
import com.TaskFlow.TaskFlowApi.modules.user.dto.request.UserDtoRequestCreate;
import com.TaskFlow.TaskFlowApi.modules.user.dto.request.UserDtoRequestUpdate;
import com.TaskFlow.TaskFlowApi.modules.user.dto.response.UserDtoResponse;
import com.TaskFlow.TaskFlowApi.modules.user.service.contract.IUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;
import java.util.Set;

@RestController
@RequestMapping("api/user")
@RequiredArgsConstructor
public class UserController implements CrudController<
        UserDtoRequestCreate,
        UserDtoRequestUpdate,
        UserDtoResponse,
        Long
        > {

    // Inyección de dependencias
    private final IUserService service;

    @Override
    public ResponseEntity<ApiResponse<Set<UserDtoResponse>>> getAll() {
        Set<UserDtoResponse> response = service.getAll();

        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("200", "Datos de usuarios", response));
    }

    @Override
    public ResponseEntity<ApiResponse<UserDtoResponse>> getById(Long id) {
        Optional<UserDtoResponse> response = service.getById(id);

        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("200", "Usuario encontrado", response.get()));
    }

    @Override
    public ResponseEntity<ApiResponse<UserDtoResponse>> create(
            UserDtoRequestCreate request
    ) {
        Optional<UserDtoResponse> response = service.create(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>("201", "Usuario creado", response.get()));
    }

    @Override
    public ResponseEntity<ApiResponse<UserDtoResponse>> update(
            Long id,
            UserDtoRequestUpdate request
    ) {
        Optional<UserDtoResponse> response = service.update(id, request);

        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("200", "Usuario actualizado", response.get()));
    }

    @Override
    public ResponseEntity<ApiResponse<Void>> delete(Long id) {
        service.delete(id);

        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("200", "Usuario eliminado exitosamente"));
    }
}