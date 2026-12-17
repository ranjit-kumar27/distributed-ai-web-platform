package com.ranjit.AI_website_building_platform.workspace_service.dto.project;


public record ProjectResponse(
        Long id,
        String name,
        String createdAt,
        String updatedAt
) {
}
