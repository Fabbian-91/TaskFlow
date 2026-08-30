package com.TaskFlow.TaskFlowApi.modules.task.entity;

import com.TaskFlow.TaskFlowApi.modules.project.entity.Project;
import com.TaskFlow.TaskFlowApi.modules.task.enums.TaskPriority;
import com.TaskFlow.TaskFlowApi.modules.task.enums.TaskStatus;
import com.TaskFlow.TaskFlowApi.modules.user.entity.User;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Set;

@Entity
@Table(name = "tbTask")
@Getter
@Setter
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "title")
    private String title;

    @Column(name = "description")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private TaskStatus status=TaskStatus.PENDING;

    @Enumerated(EnumType.STRING)
    @Column(name = "priority")
    private TaskPriority priority;

    @Column(name = "dueDate")
    private LocalDateTime dueDate=LocalDateTime.now();

    @Column(name = "createdAt")
    private LocalDateTime createdAt=LocalDateTime.now();

    @Column(name = "updateAt")
    private LocalDateTime updateAt;

    @ManyToOne
    @JoinColumn(name = "project_id")
    private Project project;

    @ManyToOne
    @JoinColumn(name = "assigned_to")
    private User assignedTo;

    @ManyToOne
    @JoinColumn(name = "created_by")
    private User createdBy;
}
