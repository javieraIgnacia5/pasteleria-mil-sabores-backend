package cl.milsabores.backend.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class CompraDtos {

    public record ItemCompra(
            @NotNull(message = "El idProducto es obligatorio")
            Long idProducto,
            @NotNull(message = "La cantidad es obligatoria")
            @Min(value = 1, message = "La cantidad debe ser al menos 1")
            Integer cantidad
    ) {}

    public record CompraRequest(
            @NotEmpty(message = "Debe incluir al menos un producto")
            @Valid
            List<ItemCompra> items,
            String direccionDespacho,
            String comunaDespacho,
            String telefonoContacto,
            String notasDespacho
    ) {}

    public record DetalleCompra(
            String nombreProducto,
            Integer cantidad,
            BigDecimal precioUnitario,
            BigDecimal subtotal
    ) {}

    public record CompraResponse(
            Long idBoleta,
            LocalDateTime fecha,
            BigDecimal total,
            String direccionDespacho,
            String comunaDespacho,
            String telefonoContacto,
            String notasDespacho,
            List<DetalleCompra> detalles
    ) {}
}