package com.ranjit.AI_website_building_platform.intelligence_service.service;



import com.ranjit.AI_website_building_platform.intelligence_service.dto.chat.StreamResponse;
import reactor.core.publisher.Flux;


public interface AiGenerationService {
    Flux<StreamResponse> streamResponse(String message, Long projectId);
}
