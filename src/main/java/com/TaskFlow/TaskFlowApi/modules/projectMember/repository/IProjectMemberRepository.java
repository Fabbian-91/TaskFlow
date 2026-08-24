package com.TaskFlow.TaskFlowApi.modules.projectMember.repository;

import com.TaskFlow.TaskFlowApi.modules.projectMember.entity.ProjectMember;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface IProjectMemberRepository extends JpaRepository<ProjectMember,Long> {
    Optional<ProjectMember> findByProjectIdAndUserId(
            Long projectId,
            Long userId
    );

    boolean existsByProjectIdAndUserId(
            Long projectId,
            Long userId
    );

    List<ProjectMember> findAllByProjectId(
            Long projectId
    );

    List<ProjectMember> findAllByProjectIdAndEnabledTrue(
            Long projectId
    );

    List<ProjectMember> findAllByUserIdAndEnabledTrue(
            Long userId
    );
}
