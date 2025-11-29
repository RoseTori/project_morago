package com.spring.springboot.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.security.SecurityScheme.In;
import io.swagger.v3.oas.models.security.SecurityScheme.Type;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Value("${app.api.title}")
    private String title;

    @Value("${app.api.description}")
    private String description;

    @Value("${app.api.version}")
    private String version;

    @Value("${app.api.server-url}")
    private String serverUrl;

    @Bean
    public OpenAPI openAPI() {

        // Define security scheme for JWT Bearer Token
        SecurityScheme bearerScheme = new SecurityScheme()
                .type(Type.HTTP)
                .scheme("bearer")
                .bearerFormat("JWT")
                .in(In.HEADER)
                .name("Authorization");

        return new OpenAPI()
                .info(new Info()
                        .title(title)
                        .description(description)
                        .version(version)
                )
                .addServersItem(new Server().url(serverUrl))

                // Add JWT security scheme
                .schemaRequirement("bearerAuth", bearerScheme)

                // Apply security globally (secured endpoints)
                .addSecurityItem(new SecurityRequirement()
                        .addList("bearerAuth"));
    }
}