package com.TaskFlow.TaskFlowApi.modules.project.repository;

import com.TaskFlow.TaskFlowApi.modules.project.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio encargado exclusivamente del acceso a datos de Project.
 */
@Repository
public interface IProjectRepository extends JpaRepository<Project, Long> {

    /**
     * Comprueba si existe un proyecto con el nombre indicado,
     * ignorando diferencias entre mayúsculas y minúsculas.
     */
    boolean existsByNameIgnoreCase(String name);

    /**
     * Comprueba si otro proyecto utiliza el nombre indicado.
     * Se usa durante la actualización para excluir al proyecto actual.
     */
    boolean existsByNameIgnoreCaseAndIdNot(String name, Long id);
}