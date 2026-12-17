package com.ranjit.AI_website_building_platform.workspace_service.dto.member;


import com.ranjit.AI_website_building_platform.common_lib.enums.ProjectRole;
import org.jspecify.annotations.NonNull;

public record UpdateMemberRoleRequest(
        @NonNull ProjectRole role
) {
}
