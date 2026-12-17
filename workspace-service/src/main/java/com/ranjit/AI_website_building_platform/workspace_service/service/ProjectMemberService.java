package com.ranjit.AI_website_building_platform.workspace_service.service;



import com.ranjit.AI_website_building_platform.workspace_service.dto.member.InviteMemberRequest;
import com.ranjit.AI_website_building_platform.workspace_service.dto.member.MemberResponse;
import com.ranjit.AI_website_building_platform.workspace_service.dto.member.UpdateMemberRoleRequest;

import java.util.List;

public interface ProjectMemberService {
    List<MemberResponse> getProjectMembers(Long projectId);

    MemberResponse inviteMember(Long projectId, InviteMemberRequest request);

    //MemberResponse updateMemberRole(Long projectId, Long memberId, InviteMemberRequest request);

    void  removeProjectMember(Long projectId, Long memberId);

    MemberResponse updateMemberRole(Long projectId, Long memberId, UpdateMemberRoleRequest request);
}
