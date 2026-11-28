package com.bibliotecavirtual.bibliotecavirtualapi.dto;

public class UsuarioResponse {

    private final Integer id;
    private final String nombre;
    private final String correo;
    private final String rol;
    private final String estado;

    public UsuarioResponse(
            Integer id,
            String nombre,
            String correo,
            String rol,
            String estado) {

        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.rol = rol;
        this.estado = estado;
    }

    public Integer getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public String getRol() {
        return rol;
    }

    public String getEstado() {
        return estado;
    }
}