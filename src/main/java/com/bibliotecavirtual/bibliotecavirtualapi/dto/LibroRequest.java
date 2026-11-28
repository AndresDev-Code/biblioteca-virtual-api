package com.bibliotecavirtual.bibliotecavirtualapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class LibroRequest {

    @NotBlank(message = "El título es obligatorio")
    @Size(max = 200, message = "El título no puede superar 200 caracteres")
    private String titulo;

    @NotBlank(message = "El autor es obligatorio")
    @Size(max = 150, message = "El autor no puede superar 150 caracteres")
    private String autor;

    @Pattern(
            regexp = "([0-9]{13}|[0-9]{9}[0-9Xx])?",
            message = "El ISBN debe tener 10 o 13 caracteres, sin espacios ni guiones"
    )
    private String isbn;

    @Size(max = 100, message = "La categoría no puede superar 100 caracteres")
    private String categoria;

    @Size(max = 255, message = "La ruta de portada no puede superar 255 caracteres")
    private String portada;

    public LibroRequest() {
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getPortada() {
        return portada;
    }

    public void setPortada(String portada) {
        this.portada = portada;
    }
}