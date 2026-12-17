package com.ranjit.AI_website_building_platform.intelligence_service.repository;


import com.ranjit.AI_website_building_platform.intelligence_service.entity.ChatSession;
import com.ranjit.AI_website_building_platform.intelligence_service.entity.ChatSessionId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChatSessionRepository extends JpaRepository<ChatSession, ChatSessionId> {
}
