package cl.milsabores.backend.service;

import cl.milsabores.backend.dto.CompraDtos.CompraRequest;
import cl.milsabores.backend.dto.CompraDtos.CompraResponse;
import cl.milsabores.backend.dto.CompraDtos.ItemCompra;
import cl.milsabores.backend.model.Boleta;
import cl.milsabores.backend.model.DetalleBoleta;
import cl.milsabores.backend.model.Producto;
import cl.milsabores.backend.model.Usuario;
import cl.milsabores.backend.repository.BoletaRepository;
import cl.milsabores.backend.repository.DetalleBoletaRepository;
import cl.milsabores.backend.repository.ProductoRepository;
import cl.milsabores.backend.repository.UsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CompraServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @Mock
    private ProductoRepository productoRepository;

    @Mock
    private BoletaRepository boletaRepository;

    @Mock
    private DetalleBoletaRepository detalleRepository;

    @InjectMocks
    private CompraService compraService;

    private Usuario usuarioCliente;
    private Producto tortaChocolate;

    @BeforeEach
    void setUp() {
        usuarioCliente = new Usuario();
        usuarioCliente.setIdUsuario(1L);
        usuarioCliente.setNombre("Cliente Prueba");
        usuarioCliente.setCorreo("cliente@milsabores.cl");

        tortaChocolate = new Producto();
        tortaChocolate.setIdProducto(10L);
        tortaChocolate.setNombre("Torta de Chocolate");
        tortaChocolate.setPrecio(new BigDecimal("18000"));
        tortaChocolate.setStock(5);
    }

    @Test
    @DisplayName("Debe registrar la compra, calcular el total real y descontar el stock")
    void comprar_exitoso_calculaTotalYDescuentaStock() {
        ItemCompra item = new ItemCompra(10L, 2);
        CompraRequest request = new CompraRequest(List.of(item));

        when(usuarioRepository.findByCorreo("cliente@milsabores.cl"))
                .thenReturn(Optional.of(usuarioCliente));
        when(productoRepository.findById(10L))
                .thenReturn(Optional.of(tortaChocolate));
        when(boletaRepository.save(any(Boleta.class))).thenAnswer(invocation -> {
            Boleta b = invocation.getArgument(0);
            if (b.getIdBoleta() == null) {
                b.setIdBoleta(100L);
            }
            return b;
        });

        CompraResponse respuesta = compraService.comprar("cliente@milsabores.cl", request);

        assertNotNull(respuesta);
        assertEquals(100L, respuesta.idBoleta());
        assertEquals(new BigDecimal("36000"), respuesta.total());
        assertEquals(1, respuesta.detalles().size());
        assertEquals("Torta de Chocolate", respuesta.detalles().get(0).producto());
        assertEquals(3, tortaChocolate.getStock());

        verify(productoRepository, times(1)).save(tortaChocolate);
        verify(detalleRepository, times(1)).save(any(DetalleBoleta.class));
        verify(boletaRepository, times(2)).save(any(Boleta.class));
    }

    @Test
    @DisplayName("Debe lanzar excepción cuando el correo del usuario no existe")
    void comprar_usuarioNoEncontrado_lanzaExcepcion() {
        CompraRequest request = new CompraRequest(List.of(new ItemCompra(10L, 1)));

        when(usuarioRepository.findByCorreo("inexistente@milsabores.cl"))
                .thenReturn(Optional.empty());

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> compraService.comprar("inexistente@milsabores.cl", request)
        );

        assertEquals("Usuario no encontrado", ex.getMessage());
        verifyNoInteractions(productoRepository, boletaRepository, detalleRepository);
    }

    @Test
    @DisplayName("Debe lanzar excepción cuando el producto solicitado no existe")
    void comprar_productoNoExiste_lanzaExcepcion() {
        CompraRequest request = new CompraRequest(List.of(new ItemCompra(999L, 1)));

        when(usuarioRepository.findByCorreo("cliente@milsabores.cl"))
                .thenReturn(Optional.of(usuarioCliente));
        when(boletaRepository.save(any(Boleta.class))).thenReturn(new Boleta());
        when(productoRepository.findById(999L)).thenReturn(Optional.empty());

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> compraService.comprar("cliente@milsabores.cl", request)
        );

        assertEquals("El producto 999 no existe", ex.getMessage());
        verify(detalleRepository, never()).save(any());
    }

    @Test
    @DisplayName("Debe lanzar excepción cuando el stock disponible es menor a la cantidad pedida")
    void comprar_stockInsuficiente_lanzaExcepcion() {
        CompraRequest request = new CompraRequest(List.of(new ItemCompra(10L, 8)));

        when(usuarioRepository.findByCorreo("cliente@milsabores.cl"))
                .thenReturn(Optional.of(usuarioCliente));
        when(boletaRepository.save(any(Boleta.class))).thenReturn(new Boleta());
        when(productoRepository.findById(10L)).thenReturn(Optional.of(tortaChocolate));

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> compraService.comprar("cliente@milsabores.cl", request)
        );

        assertEquals("Stock insuficiente para Torta de Chocolate", ex.getMessage());
        assertEquals(5, tortaChocolate.getStock());
        verify(productoRepository, never()).save(any());
        verify(detalleRepository, never()).save(any());
    }
}