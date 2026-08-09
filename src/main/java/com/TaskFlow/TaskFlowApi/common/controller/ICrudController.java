package com.TaskFlow.TaskFlowApi.common.controller;

import com.TaskFlow.TaskFlowApi.common.response.ApiResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

public interface ICrudController<CreateRequest, UpdateRequest, Response, ID extends Number> {

    @GetMapping
    ResponseEntity<ApiResponse<Set<Response>>> getAll();

    @GetMapping("/{id}")
    ResponseEntity<ApiResponse<Response>> getById(
            @PathVariable
            @NotNull(message = "El id es obligatorio")
            @Positive(message = "El id debe ser un número mayor a 0")
            ID id
    );

    @PostMapping
    ResponseEntity<ApiResponse<Response>> create(
            @Valid @RequestBody CreateRequest request
    );

    @PutMapping("/{id}")
    ResponseEntity<ApiResponse<Response>> update(
            @PathVariable
            @NotNull(message = "El id es requerido")
            @Positive(message = "El id debe ser un número mayor a 0")
            ID id,

            @Valid @RequestBody UpdateRequest request
    );

    @DeleteMapping("/{id}")
    ResponseEntity<ApiResponse<Void>> delete(
            @PathVariable
            @NotNull(message = "El id es requerido")
            @Positive(message = "El id debe ser un número mayor a 0")
            ID id
    );
}