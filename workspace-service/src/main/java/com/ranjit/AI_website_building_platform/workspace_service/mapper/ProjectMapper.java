package com.ranjit.AI_website_building_platform.workspace_service.mapper;


import com.ranjit.AI_website_building_platform.common_lib.enums.ProjectRole;
import com.ranjit.AI_website_building_platform.workspace_service.dto.project.ProjectResponse;
import com.ranjit.AI_website_building_platform.workspace_service.dto.project.ProjectSummaryResponse;
import com.ranjit.AI_website_building_platform.workspace_service.entity.Project;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProjectMapper {

    ProjectResponse toProjectResponse(Project project);


    ProjectSummaryResponse toProjectSummaryResponse(Project project, ProjectRole role);


    List<ProjectSummaryResponse> toListProjectSummaryResponse(List<Project> projects);

}
