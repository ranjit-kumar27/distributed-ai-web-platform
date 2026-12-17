package com.ranjit.AI_website_building_platform.account_service.mapper;


import com.ranjit.AI_website_building_platform.account_service.dto.auth.SignupRequest;
import com.ranjit.AI_website_building_platform.account_service.dto.auth.UserProfileResponse;
import com.ranjit.AI_website_building_platform.account_service.entity.User;
import com.ranjit.AI_website_building_platform.common_lib.dto.UserDto;
import com.ranjit.AI_website_building_platform.common_lib.security.JwtUserPrincipal;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User toEntity(SignupRequest signupRequest);

    @Mapping(source = "userId",target = "id")
    UserProfileResponse toUserProfileResponse(JwtUserPrincipal user);

    UserDto toUserDto(User user);
}
