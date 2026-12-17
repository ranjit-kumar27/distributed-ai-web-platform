package com.ranjit.AI_website_building_platform.workspace_service.dto.project;



import com.ranjit.AI_website_building_platform.common_lib.enums.ProjectRole;

import java.time.Instant;

public record ProjectSummaryResponse(
        Long id,
        String name,
        Instant createdAt,
        Instant updatedAt,
        ProjectRole role
) {
}
