package com.ranjit.AI_website_building_platform.workspace_service.repository;


import com.ranjit.AI_website_building_platform.workspace_service.entity.ProcessedEvent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProcessedEventRepository extends JpaRepository<ProcessedEvent, String> {
}
