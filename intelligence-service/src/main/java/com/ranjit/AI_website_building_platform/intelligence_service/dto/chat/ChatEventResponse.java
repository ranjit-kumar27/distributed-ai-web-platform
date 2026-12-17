package com.ranjit.AI_website_building_platform.intelligence_service.dto.chat;


import com.ranjit.AI_website_building_platform.common_lib.enums.ChatEventType;

public record ChatEventResponse(
        Long id,
        ChatEventType type,
        Integer sequenceOrder,
        String content,
        String filePath,
        String metadata
) {
}
