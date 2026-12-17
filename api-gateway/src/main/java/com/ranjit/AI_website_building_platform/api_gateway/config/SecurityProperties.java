package com.ranjit.AI_website_building_platform.api_gateway.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

import java.util.List;

@Getter
@Setter
@ConfigurationProperties(prefix = "app.security")
@Component
public class SecurityProperties {

    private List<String> publicRoutes;

}
