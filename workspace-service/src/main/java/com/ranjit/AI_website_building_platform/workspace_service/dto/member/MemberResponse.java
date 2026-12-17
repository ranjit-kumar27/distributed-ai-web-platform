package com.ranjit.AI_website_building_platform.workspace_service.dto.member;



import com.ranjit.AI_website_building_platform.common_lib.enums.ProjectRole;

import java.time.Instant;

public record MemberResponse(
        Long userId,
        String username,
        String name,
        ProjectRole projectRole,
        Instant invitedAt

) {
}

