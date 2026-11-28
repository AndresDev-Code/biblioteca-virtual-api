package com.bibliotecavirtual.bibliotecavirtualapi.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class UsuarioRequest {

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 100, message = "El nombre no puede superar 100 caracteres")
    private String nombre;

    @NotBlank(message = "El correo es obligatorio")
    @Email(message = "El correo debe tener un formato válido")
    @Size(max = 150, message = "El correo no puede superar 150 caracteres")
    private String correo;

    @NotBlank(message = "El rol es obligatorio")
    @Pattern(
            regexp = "ESTUDIANTE|BIBLIOTECARIO|ADMINISTRADOR",
            message = "El rol debe ser ESTUDIANTE, BIBLIOTECARIO o ADMINISTRADOR"
    )
    private String rol;

    @NotBlank(message = "El estado es obligatorio")
    @Pattern(
            regexp = "ACTIVO|INACTIVO",
            message = "El estado debe ser ACTIVO o INACTIVO"
    )
    private String estado;

    public UsuarioRequest() {
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}