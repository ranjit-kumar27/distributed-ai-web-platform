package com.ranjit.AI_website_building_platform.workspace_service.service;



import com.ranjit.AI_website_building_platform.common_lib.enums.ProjectPermission;
import com.ranjit.AI_website_building_platform.workspace_service.dto.project.ProjectRequest;
import com.ranjit.AI_website_building_platform.workspace_service.dto.project.ProjectResponse;
import com.ranjit.AI_website_building_platform.workspace_service.dto.project.ProjectSummaryResponse;

import java.util.List;

public interface ProjectService {
    List<ProjectSummaryResponse> getUserProjects();

    ProjectSummaryResponse getUserProjectById(Long id);

    ProjectResponse createProject(ProjectRequest request);

    ProjectResponse updateProject(Long id, ProjectRequest request);

    void softDelete(Long id);

    boolean hasPermission(Long projectId, ProjectPermission permission);
}
