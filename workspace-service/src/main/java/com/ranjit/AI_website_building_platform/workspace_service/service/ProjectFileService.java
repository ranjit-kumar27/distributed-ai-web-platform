package com.ranjit.AI_website_building_platform.workspace_service.service;


import com.ranjit.AI_website_building_platform.common_lib.dto.FileTreeDto;
import com.ranjit.AI_website_building_platform.workspace_service.dto.project.FileContentResponse;

public interface ProjectFileService {
    FileTreeDto getFileTree(Long projectId);

    String getFileContent(Long projectId, String path);

    void saveFile(Long projectId, String filePath, String fileContent);

}
