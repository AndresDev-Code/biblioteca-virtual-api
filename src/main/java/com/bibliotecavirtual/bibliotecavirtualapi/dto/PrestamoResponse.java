package com.bibliotecavirtual.bibliotecavirtualapi.dto;

import java.time.LocalDate;

public class PrestamoResponse {

    private final Integer id;
    private final Integer usuarioId;
    private final String nombreUsuario;
    private final Integer libroId;
    private final String tituloLibro;
    private final LocalDate fechaPrestamo;
    private final LocalDate fechaLimite;
    private final LocalDate fechaDevolucion;
    private final String estado;

    public PrestamoResponse(
            Integer id,
            Integer usuarioId,
            String nombreUsuario,
            Integer libroId,
            String tituloLibro,
            LocalDate fechaPrestamo,
            LocalDate fechaLimite,
            LocalDate fechaDevolucion,
            String estado) {

        this.id = id;
        this.usuarioId = usuarioId;
        this.nombreUsuario = nombreUsuario;
        this.libroId = libroId;
        this.tituloLibro = tituloLibro;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaLimite = fechaLimite;
        this.fechaDevolucion = fechaDevolucion;
        this.estado = estado;
    }

    public Integer getId() {
        return id;
    }

    public Integer getUsuarioId() {
        return usuarioId;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public Integer getLibroId() {
        return libroId;
    }

    public String getTituloLibro() {
        return tituloLibro;
    }

    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }

    public LocalDate getFechaLimite() {
        return fechaLimite;
    }

    public LocalDate getFechaDevolucion() {
        return fechaDevolucion;
    }

    public String getEstado() {
        return estado;
    }
}