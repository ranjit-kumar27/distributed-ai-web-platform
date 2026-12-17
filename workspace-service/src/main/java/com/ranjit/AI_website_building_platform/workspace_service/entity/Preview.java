package com.ranjit.AI_website_building_platform.workspace_service.entity;


import com.ranjit.AI_website_building_platform.common_lib.enums.PreviewStatus;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
public class Preview {
    private Long id;

    private Project project;

    private String namespace;
    private String podName;
    private String previewUrl;

    private PreviewStatus status;

    private Instant startedAt;
    private Instant terminatedAt;

    private Instant createdAt;
}
