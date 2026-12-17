package com.ranjit.AI_website_building_platform.intelligence_service.dto.chat;

public record ChatRequest(
        String message,
        Long projectId
) {
}
