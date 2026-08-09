package com.TaskFlow.TaskFlowApi.modules.projectMember.repository;

import com.TaskFlow.TaskFlowApi.modules.projectMember.entity.ProjectMember;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IProjectMemberRepository extends JpaRepository<ProjectMember,Long> {
}
