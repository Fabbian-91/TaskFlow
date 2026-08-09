package com.TaskFlow.TaskFlowApi.modules.project.controller;

import com.TaskFlow.TaskFlowApi.common.controller.ICrudController;
import com.TaskFlow.TaskFlowApi.common.response.ApiResponse;
import com.TaskFlow.TaskFlowApi.modules.project.dto.request.ProjectDtoRequestCreate;
import com.TaskFlow.TaskFlowApi.modules.project.dto.request.ProjectDtoRequestUpdate;
import com.TaskFlow.TaskFlowApi.modules.project.dto.response.ProjectDtoResponse;
import com.TaskFlow.TaskFlowApi.modules.project.service.contract.IProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;
import java.util.Set;

@RequiredArgsConstructor
@RestController
@RequestMapping("api/project")

public class ProjectController implements ICrudController<ProjectDtoRequestCreate, ProjectDtoRequestUpdate,ProjectDtoResponse,Long> {

    //Inyección de dependencias
    private final IProjectService _projectService;


    @Override
    public ResponseEntity<ApiResponse<Set<ProjectDtoResponse>>> getAll() {
        //Consultamos todos los proyectos
        Set<ProjectDtoResponse> responses=_projectService.getAll();
        //Respondemos la consulta de todos los proyectos
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("200","Datos de proyectos",responses));
    }

    @Override
    public ResponseEntity<ApiResponse<ProjectDtoResponse>> getById(Long id) {
        //Cosultamos el project con el id enviado
        Optional<ProjectDtoResponse> response=_projectService.getById(id);

        //Respondemos la consulta
        return  ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("200","Datos del proyecto",response.get()));
    }

    @Override
    public ResponseEntity<ApiResponse<ProjectDtoResponse>> create(ProjectDtoRequestCreate projectDtoRequestCreate) {
        ProjectDtoResponse response=_projectService.create(projectDtoRequestCreate);

        return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<>("201","Proyecto creado exitosamente.",response));
    }

    @Override
    public ResponseEntity<ApiResponse<ProjectDtoResponse>> update(Long aLong, ProjectDtoRequestUpdate projectDtoRequestUpdate) {
        Optional<ProjectDtoResponse> response=_projectService.update(aLong,projectDtoRequestUpdate);

        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse<>("200","Proyecto Actualizado Correctamente",response.get()));
    }

    @Override
    public ResponseEntity<ApiResponse<Void>> delete(Long aLong) {
        _projectService.delete(aLong);
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse<>("200","Datos del project eliminado"));
    }
}
