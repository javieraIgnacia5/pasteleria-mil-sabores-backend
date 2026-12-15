package cl.milsabores.backend.controller;

import cl.milsabores.backend.dto.CompraDtos.*;
import cl.milsabores.backend.service.CompraService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/compras")
@Tag(name = "Compras", description = "Proceso transaccional de compra, validación de stock y generación de boleta")
@SecurityRequirement(name = "bearerAuth")
public class CompraController {

    private final CompraService compraService;

    public CompraController(CompraService compraService) {
        this.compraService = compraService;
    }

    @PostMapping
    @Operation(
            summary = "Registrar una compra",
            description = "Valida stock disponible, calcula precios reales desde base de datos, descuenta inventario y emite la boleta para el usuario autenticado."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Compra registrada y boleta generada exitosamente"),
            @ApiResponse(responseCode = "400", description = "Stock insuficiente, producto inexistente o datos inválidos"),
            @ApiResponse(responseCode = "401", description = "Usuario no autenticado o token JWT inválido")
    })
    public ResponseEntity<CompraResponse> comprar(@Valid @RequestBody CompraRequest req,
                                                  Authentication authentication) {
        return ResponseEntity.status(201)
                .body(compraService.comprar(authentication.getName(), req));
    }
}