package com.ranjit.AI_website_building_platform.account_service.service;


import com.ranjit.AI_website_building_platform.account_service.dto.auth.AuthResponse;
import com.ranjit.AI_website_building_platform.account_service.dto.auth.LoginRequest;
import com.ranjit.AI_website_building_platform.account_service.dto.auth.SignupRequest;

public interface AuthService {
    AuthResponse signup(SignupRequest request);

    AuthResponse login(LoginRequest request);
}
