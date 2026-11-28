package com.bibliotecavirtual.bibliotecavirtualapi.dto;

public class LibroResponse {

    private final Integer id;
    private final String titulo;
    private final String autor;
    private final String isbn;
    private final String categoria;
    private final String portada;
    private final String estado;

    public LibroResponse(
            Integer id,
            String titulo,
            String autor,
            String isbn,
            String categoria,
            String portada,
            String estado) {

        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.categoria = categoria;
        this.portada = portada;
        this.estado = estado;
    }

    public Integer getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getPortada() {
        return portada;
    }

    public String getEstado() {
        return estado;
    }
}