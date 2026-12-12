package cl.milsabores.backend.controller;

import cl.milsabores.backend.dto.UsuarioDtos.UsuarioCreateRequest;
import cl.milsabores.backend.dto.UsuarioDtos.UsuarioResponse;
import cl.milsabores.backend.dto.UsuarioDtos.UsuarioUpdateRequest;
import cl.milsabores.backend.model.Usuario;
import cl.milsabores.backend.repository.UsuarioRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/api/v1/usuarios")
public class UsuarioController {

    private static final Set<String> ROLES_VALIDOS = Set.of("ADMIN", "VENDEDOR", "CLIENTE");

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioController(UsuarioRepository usuarioRepository,
                             PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping
    public List<UsuarioResponse> listarUsuarios() {
        return usuarioRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioResponse> buscarPorId(@PathVariable Long id) {
        return usuarioRepository.findById(id)
                .map(this::toResponse)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<UsuarioResponse> crearUsuario(@Valid @RequestBody UsuarioCreateRequest req) {
        if (usuarioRepository.findByCorreo(req.correo()).isPresent()) {
            throw new IllegalArgumentException("Ya existe un usuario con el correo " + req.correo());
        }

        String rolNormalizado = normalizarRol(req.rol());

        Usuario usuario = new Usuario();
        usuario.setNombre(req.nombre().trim());
        usuario.setCorreo(req.correo().trim().toLowerCase());
        usuario.setPasswordHash(passwordEncoder.encode(req.password()));
        usuario.setRol(rolNormalizado);

        Usuario guardado = usuarioRepository.save(usuario);
        return ResponseEntity.status(201).body(toResponse(guardado));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UsuarioResponse> actualizarUsuario(
            @PathVariable Long id,
            @Valid @RequestBody UsuarioUpdateRequest req) {

        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado con id " + id));

        String nuevoCorreo = req.correo().trim().toLowerCase();
        usuarioRepository.findByCorreo(nuevoCorreo)
                .filter(existente -> !existente.getIdUsuario().equals(id))
                .ifPresent(existente -> {
                    throw new IllegalArgumentException("El correo " + nuevoCorreo + " ya está en uso");
                });

        usuario.setNombre(req.nombre().trim());
        usuario.setCorreo(nuevoCorreo);
        usuario.setRol(normalizarRol(req.rol()));

        if (req.password() != null && !req.password().isBlank()) {
            usuario.setPasswordHash(passwordEncoder.encode(req.password()));
        }

        Usuario actualizado = usuarioRepository.save(usuario);
        return ResponseEntity.ok(toResponse(actualizado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarUsuario(@PathVariable Long id) {
        if (!usuarioRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        usuarioRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    private String normalizarRol(String rol) {
        String r = rol.trim().toUpperCase();
        if (!ROLES_VALIDOS.contains(r)) {
            throw new IllegalArgumentException("Rol inválido. Debe ser ADMIN, VENDEDOR o CLIENTE");
        }
        return r;
    }

    private UsuarioResponse toResponse(Usuario u) {
        return new UsuarioResponse(u.getIdUsuario(), u.getNombre(), u.getCorreo(), u.getRol());
    }
}