package cl.milsabores.backend.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        final String securitySchemeName = "bearerAuth";

        return new OpenAPI()
                .info(new Info()
                        .title("Pastelería Mil Sabores - API REST")
                        .version("1.0")
                        .description(
                                "API REST para la gestión de autenticación, usuarios, productos, " +
                                        "categorías, boletas y detalles de compra de Pastelería Mil Sabores. " +
                                        "Soporta roles ADMIN, VENDEDOR y CLIENTE mediante JWT."
                        )
                        .contact(new Contact().name("Equipo Pastelería Mil Sabores")))
                .addSecurityItem(new SecurityRequirement().addList(securitySchemeName))
                .components(new Components()
                        .addSecuritySchemes(securitySchemeName,
                                new SecurityScheme()
                                        .name(securitySchemeName)
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("bearer")
                                        .bearerFormat("JWT")
                                        .description("Ingresa el token JWT obtenido en /api/v1/auth/login")));
    }
}