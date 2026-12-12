package cl.milsabores.backend.controller;

import cl.milsabores.backend.dto.BoletaDtos.BoletaResponse;
import cl.milsabores.backend.dto.BoletaDtos.DetalleBoletaResponse;
import cl.milsabores.backend.model.Boleta;
import cl.milsabores.backend.repository.BoletaRepository;
import cl.milsabores.backend.repository.DetalleBoletaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/boletas")
public class BoletaController {

    private final BoletaRepository boletaRepository;
    private final DetalleBoletaRepository detalleBoletaRepository;

    public BoletaController(BoletaRepository boletaRepository,
                            DetalleBoletaRepository detalleBoletaRepository) {
        this.boletaRepository = boletaRepository;
        this.detalleBoletaRepository = detalleBoletaRepository;
    }

    @GetMapping
    public List<BoletaResponse> listarBoletas() {
        return boletaRepository.findAllByOrderByFechaDesc()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @GetMapping("/mis-compras")
    public List<BoletaResponse> misCompras(Authentication authentication) {
        String correo = authentication.getName();
        return boletaRepository.findByUsuarioCorreoOrderByFechaDesc(correo)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<BoletaResponse> buscarPorId(@PathVariable Long id) {
        return boletaRepository.findById(id)
                .map(this::toResponse)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarBoleta(@PathVariable Long id) {
        if (!boletaRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        boletaRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    private BoletaResponse toResponse(Boleta boleta) {
        List<DetalleBoletaResponse> detalles = detalleBoletaRepository
                .findByBoletaIdBoleta(boleta.getIdBoleta())
                .stream()
                .map(d -> new DetalleBoletaResponse(
                        d.getIdDetalle(),
                        d.getProducto().getIdProducto(),
                        d.getProducto().getNombre(),
                        d.getCantidad(),
                        d.getPrecioUnitario(),
                        d.getSubtotal()
                ))
                .toList();

        return new BoletaResponse(
                boleta.getIdBoleta(),
                boleta.getFecha(),
                boleta.getTotal(),
                boleta.getUsuario().getIdUsuario(),
                boleta.getUsuario().getNombre(),
                boleta.getUsuario().getCorreo(),
                boleta.getDireccionDespacho(),
                boleta.getComunaDespacho(),
                boleta.getTelefonoContacto(),
                boleta.getNotasDespacho(),
                detalles
        );
    }
}