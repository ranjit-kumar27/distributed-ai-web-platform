package com.ranjit.AI_website_building_platform.workspace_service.service;


import com.ranjit.AI_website_building_platform.workspace_service.dto.project.DeployResponse;

public interface DeploymentService {

    DeployResponse deploy(Long projectId);
}
