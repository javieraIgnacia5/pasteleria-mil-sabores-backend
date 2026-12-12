package cl.milsabores.backend.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class UsuarioDtos {

    public record UsuarioResponse(
            Long idUsuario,
            String nombre,
            String correo,
            String rol
    ) {}

    public record UsuarioCreateRequest(
            @NotBlank(message = "El nombre es obligatorio")
            String nombre,
            @NotBlank(message = "El correo es obligatorio")
            @Email(message = "El formato del correo no es válido")
            String correo,
            @NotBlank(message = "La contraseña es obligatoria")
            @Size(min = 6, message = "La contraseña debe tener al menos 6 caracteres")
            String password,
            @NotBlank(message = "El rol es obligatorio")
            String rol
    ) {}

    public record UsuarioUpdateRequest(
            @NotBlank(message = "El nombre es obligatorio")
            String nombre,
            @NotBlank(message = "El correo es obligatorio")
            @Email(message = "El formato del correo no es válido")
            String correo,
            String password,
            @NotBlank(message = "El rol es obligatorio")
            String rol
    ) {}
}