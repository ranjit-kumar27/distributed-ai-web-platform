package com.ranjit.AI_website_building_platform.account_service.dto.auth;

public record UserProfileResponse(
        Long id,
        String username,
        String name
) {
}
