package com.TaskFlow.TaskFlowApi.modules.task.repository;

import com.TaskFlow.TaskFlowApi.modules.task.entity.Task;
import com.TaskFlow.TaskFlowApi.modules.task.enums.TaskPriority;
import com.TaskFlow.TaskFlowApi.modules.task.enums.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ITaskRepository extends JpaRepository<Task,Long> {
    List<Task> findByProjectId(Long projectId);

    List<Task> findByAssignedToId(Long userId);

    List<Task> findByCreatedById(Long userId);

    List<Task> findByStatus(TaskStatus status);

    List<Task> findByPriority(TaskPriority priority);

    Optional<Task> findByIdAndProjectId(Long taskId, Long projectId);

    boolean existsByIdAndProjectId(Long taskId, Long projectId);
}
