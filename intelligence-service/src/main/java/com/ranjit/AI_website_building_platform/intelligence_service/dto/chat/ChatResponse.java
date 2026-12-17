package com.ranjit.AI_website_building_platform.intelligence_service.dto.chat;



import com.ranjit.AI_website_building_platform.common_lib.enums.MessageRole;

import java.time.Instant;
import java.util.List;

public record ChatResponse(
        Long id,
        MessageRole role,
        List<ChatEventResponse> events,
        String content,
        Integer tokensUsed,
        Instant createdAt
) {
}
