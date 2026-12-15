package cl.milsabores.backend.controller;

import cl.milsabores.backend.model.Boleta;
import cl.milsabores.backend.service.BoletaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/boletas")
@Tag(name = "Boletas", description = "Consulta y administración de boletas registradas en el sistema")
@SecurityRequirement(name = "bearerAuth")
public class BoletaController {

    private final BoletaService boletaService;

    public BoletaController(BoletaService boletaService) {
        this.boletaService = boletaService;
    }

    @GetMapping
    @Operation(summary = "Listar todas las boletas", description = "Obtiene el listado general de boletas emitidas.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Listado de boletas obtenido"),
            @ApiResponse(responseCode = "403", description = "Sin permisos para consultar todas las boletas")
    })
    public List<Boleta> listarBoletas() {
        return boletaService.listarBoletas();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar boleta por ID", description = "Obtiene una boleta específica por su identificador.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Boleta encontrada"),
            @ApiResponse(responseCode = "404", description = "Boleta no encontrada")
    })
    public ResponseEntity<Boleta> buscarPorId(@PathVariable Long id) {
        return boletaService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Crear una boleta", description = "Registra manualmente una boleta en el sistema.")
    @ApiResponse(responseCode = "201", description = "Boleta creada correctamente")
    public ResponseEntity<Boleta> crearBoleta(@RequestBody Boleta boleta) {
        boleta.setIdBoleta(null);
        Boleta nueva = boletaService.guardarBoleta(boleta);
        return ResponseEntity.status(201).body(nueva);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar una boleta", description = "Modifica los datos de una boleta existente.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Boleta actualizada"),
            @ApiResponse(responseCode = "404", description = "Boleta no encontrada")
    })
    public ResponseEntity<Boleta> actualizarBoleta(
            @PathVariable Long id,
            @RequestBody Boleta boleta) {

        if (boletaService.buscarPorId(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        boleta.setIdBoleta(id);
        return ResponseEntity.ok(boletaService.guardarBoleta(boleta));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar una boleta", description = "Elimina una boleta por su ID.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Boleta eliminada"),
            @ApiResponse(responseCode = "404", description = "Boleta no encontrada")
    })
    public ResponseEntity<Void> eliminarBoleta(@PathVariable Long id) {
        if (boletaService.buscarPorId(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        boletaService.eliminarBoleta(id);
        return ResponseEntity.noContent().build();
    }
}