package com.ranjit.AI_website_building_platform.intelligence_service.mapper;



import com.ranjit.AI_website_building_platform.intelligence_service.dto.chat.ChatResponse;
import com.ranjit.AI_website_building_platform.intelligence_service.entity.ChatMessage;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ChatMapper {

    List<ChatResponse> fromListOfChatMessage(List<ChatMessage> chatMessageList);
}
