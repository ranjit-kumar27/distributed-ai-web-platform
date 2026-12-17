package com.ranjit.AI_website_building_platform.account_service.dto.auth;

public record AuthResponse(
        String token,
        UserProfileResponse user
) {
    
}
