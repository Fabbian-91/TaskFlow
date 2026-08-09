package com.TaskFlow.TaskFlowApi.modules.projectMember.entity;

import com.TaskFlow.TaskFlowApi.modules.project.entity.Project;
import com.TaskFlow.TaskFlowApi.modules.role.entity.Role;
import com.TaskFlow.TaskFlowApi.modules.user.entity.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "tbProjectMember",
        uniqueConstraints = {
                @UniqueConstraint(
                        columnNames ={"project_id","user_id"}
                )
        }
        )
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProjectMember {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;

    @ManyToOne
    @JoinColumn(name = "project_id",
                referencedColumnName = "id"
    )
    private Project project;

    @ManyToOne
    @JoinColumn(name ="user_id",
            referencedColumnName = "id"
    )
    private User user;

    @ManyToOne
    @JoinColumn(name = "role_id",
            referencedColumnName = "id"
    )
    private Role role;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name ="enabled",nullable = false)
    private boolean enabled;
}
