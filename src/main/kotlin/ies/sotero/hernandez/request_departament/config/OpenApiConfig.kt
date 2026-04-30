package ies.sotero.hernandez.request_departament.config

import io.swagger.v3.oas.models.Components
import io.swagger.v3.oas.models.OpenAPI
import io.swagger.v3.oas.models.info.Info
import io.swagger.v3.oas.models.security.SecurityRequirement
import io.swagger.v3.oas.models.security.SecurityScheme
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class OpenApiConfig {

    @Bean
    fun openApi(): OpenAPI = OpenAPI()
        .info(
            Info()
                .title("Request Department API")
                .version("0.0.1")
                .description("Backoffice de gestión de pedidos para restaurantes")
        )
        .addSecurityItem(SecurityRequirement().addList("Bearer"))
        .components(
            Components().addSecuritySchemes(
                "Bearer",
                SecurityScheme()
                    .name("Bearer")
                    .type(SecurityScheme.Type.HTTP)
                    .scheme("bearer")
                    .bearerFormat("JWT")
                    .description("Pega aquí el token obtenido en POST /api/v1/auth/login")
            )
        )
}
