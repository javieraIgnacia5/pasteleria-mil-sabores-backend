package cl.milsabores.backend.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class BoletaDtos {

    public record DetalleBoletaResponse(
            Long idDetalle,
            Long idProducto,
            String nombreProducto,
            Integer cantidad,
            BigDecimal precioUnitario,
            BigDecimal subtotal
    ) {}

    public record BoletaResponse(
            Long idBoleta,
            LocalDateTime fecha,
            BigDecimal total,
            Long idUsuario,
            String nombreUsuario,
            String correoUsuario,
            String direccionDespacho,
            String comunaDespacho,
            String telefonoContacto,
            String notasDespacho,
            List<DetalleBoletaResponse> detalles
    ) {}
}