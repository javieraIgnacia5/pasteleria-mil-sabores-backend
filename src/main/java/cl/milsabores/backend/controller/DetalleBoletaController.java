package cl.milsabores.backend.controller;

import cl.milsabores.backend.model.DetalleBoleta;
import cl.milsabores.backend.service.DetalleBoletaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/detalles-boleta")
@Tag(name = "Detalles de Boleta", description = "Consulta y administración de líneas de detalle asociadas a boletas")
@SecurityRequirement(name = "bearerAuth")
public class DetalleBoletaController {

    private final DetalleBoletaService detalleService;

    public DetalleBoletaController(DetalleBoletaService detalleService) {
        this.detalleService = detalleService;
    }

    @GetMapping
    @Operation(summary = "Listar detalles de boleta", description = "Obtiene todas las líneas de detalle registradas.")
    @ApiResponse(responseCode = "200", description = "Listado de detalles obtenido")
    public List<DetalleBoleta> listarDetalles() {
        return detalleService.listarDetalles();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar detalle por ID", description = "Obtiene un detalle de boleta específico.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Detalle encontrado"),
            @ApiResponse(responseCode = "404", description = "Detalle no encontrado")
    })
    public ResponseEntity<DetalleBoleta> buscarPorId(@PathVariable Long id) {
        return detalleService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Crear detalle de boleta", description = "Registra una línea de detalle de boleta.")
    @ApiResponse(responseCode = "201", description = "Detalle creado correctamente")
    public ResponseEntity<DetalleBoleta> crearDetalle(@RequestBody DetalleBoleta detalle) {
        detalle.setIdDetalle(null);
        DetalleBoleta nuevo = detalleService.guardarDetalle(detalle);
        return ResponseEntity.status(201).body(nuevo);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar detalle de boleta", description = "Modifica una línea de detalle existente.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Detalle actualizado"),
            @ApiResponse(responseCode = "404", description = "Detalle no encontrado")
    })
    public ResponseEntity<DetalleBoleta> actualizarDetalle(
            @PathVariable Long id,
            @RequestBody DetalleBoleta detalle) {

        if (detalleService.buscarPorId(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        detalle.setIdDetalle(id);
        return ResponseEntity.ok(detalleService.guardarDetalle(detalle));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar detalle de boleta", description = "Elimina una línea de detalle por su ID.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Detalle eliminado"),
            @ApiResponse(responseCode = "404", description = "Detalle no encontrado")
    })
    public ResponseEntity<Void> eliminarDetalle(@PathVariable Long id) {
        if (detalleService.buscarPorId(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        detalleService.eliminarDetalle(id);
        return ResponseEntity.noContent().build();
    }
}