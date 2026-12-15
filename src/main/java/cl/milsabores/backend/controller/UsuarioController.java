package cl.milsabores.backend.controller;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/usuarios")
@Tag(name = "Usuarios", description = "Administración de usuarios y roles (exclusivo ADMIN)")
@SecurityRequirement(name = "bearerAuth")
public class UsuarioController {

    // Los endpoints de usuarios se implementarán
    // cuando se configure Spring Security y JWT.

}