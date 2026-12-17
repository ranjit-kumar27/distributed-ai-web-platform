package com.ranjit.AI_website_building_platform.workspace_service.dto.member;


import com.ranjit.AI_website_building_platform.common_lib.enums.ProjectRole;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.jspecify.annotations.NonNull;

public record InviteMemberRequest(
       @Email @NotBlank String username,
       @NonNull ProjectRole role

) {
}
