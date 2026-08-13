package org.acme.dashboard.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.security.SecurityScheme;

@Configuration
public class OpenApiSecurityConfig {

    public static final String USER_ROLE_SCHEME = "X-User-Role";

    @Bean
    OpenAPI openAPI() {
        return new OpenAPI()
                .components(new Components()
                        .addSecuritySchemes(USER_ROLE_SCHEME, new SecurityScheme()
                                .name(SecurityHeaders.USER_ROLE)
                                .type(SecurityScheme.Type.APIKEY)
                                .in(SecurityScheme.In.HEADER)
                                .description(
                                        "Required on @PreAuthorize feature endpoints: USER, MODERATOR, or ADMINISTRATOR")));
    }
}
