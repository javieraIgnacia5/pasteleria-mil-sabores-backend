package cl.milsabores.backend.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeIn;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "API Pastelería Mil Sabores",
                version = "1.0.0",
                description = "Documentación REST de Pastelería Mil Sabores. " +
                        "Roles soportados: CLIENTE (compras e historial), " +
                        "VENDEDOR (gestión de catálogo y despacho de órdenes) y " +
                        "ADMIN (acceso total incluyendo gestión de usuarios).",
                contact = @Contact(name = "Equipo Pastelería Mil Sabores")
        )
)
@SecurityScheme(
        name = "bearerAuth",
        description = "Ingresa el token JWT obtenido en /api/v1/auth/login",
        scheme = "bearer",
        type = SecuritySchemeType.HTTP,
        bearerFormat = "JWT",
        in = SecuritySchemeIn.HEADER
)
public class OpenApiConfig {
}