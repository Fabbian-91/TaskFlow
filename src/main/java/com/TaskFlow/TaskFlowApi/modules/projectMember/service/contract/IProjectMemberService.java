package com.TaskFlow.TaskFlowApi.modules.projectMember.service.contract;

import com.TaskFlow.TaskFlowApi.common.service.ICrudService;
import com.TaskFlow.TaskFlowApi.modules.projectMember.dto.request.ProjectMemberDtoRequestCreate;
import com.TaskFlow.TaskFlowApi.modules.projectMember.dto.request.ProjectMemberDtoRequestUpdate;
import com.TaskFlow.TaskFlowApi.modules.projectMember.dto.response.ProjectMemberDtoResponse;
import com.TaskFlow.TaskFlowApi.modules.projectMember.entity.ProjectMember;

import java.util.List;

//Falta agregar los dto de para recibir los request
public interface IProjectMemberService extends ICrudService<ProjectMemberDtoRequestCreate,ProjectMemberDtoRequestUpdate,ProjectMemberDtoResponse,Long> {
    ProjectMember addMember(Long projectId, Long userId, Long roleId);

    ProjectMember getMember(Long projectId, Long userId);

    List<ProjectMember> getMembersByProject(Long projectId);

    List<ProjectMember> getActiveMembersByProject(Long projectId);

    ProjectMember updateMemberRole(
            Long projectId,
            Long userId,
            Long roleId
    );

    void removeMember(Long projectId, Long userId);
}
