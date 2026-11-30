package com.oscarstickland.nudgeapi.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI nudgeOpenAPI() {
        return new OpenAPI().info(new Info()
                .title("Nudge API")
                .version("1.0")
                .description("Backend for Nudge API."));
    }
}
