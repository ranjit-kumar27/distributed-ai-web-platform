package com.ranjit.AI_website_building_platform.workspace_service.mapper;

import com.ranjit.AI_website_building_platform.common_lib.dto.FileNode;
import com.ranjit.AI_website_building_platform.workspace_service.entity.ProjectFile;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProjectFileMapper {
    List<FileNode> toListOfFileNode(List<ProjectFile> projectFileList);
}
