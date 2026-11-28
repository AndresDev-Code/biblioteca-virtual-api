package com.bibliotecavirtual.bibliotecavirtualapi.controller;

import com.bibliotecavirtual.bibliotecavirtualapi.dto.LibroRequest;
import com.bibliotecavirtual.bibliotecavirtualapi.dto.LibroResponse;
import com.bibliotecavirtual.bibliotecavirtualapi.service.LibroService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/libros")
public class LibroController {

    private final LibroService libroService;

    public LibroController(LibroService libroService) {
        this.libroService = libroService;
    }

    @GetMapping
    public List<LibroResponse> listarLibros() {
        return libroService.listarLibros();
    }

    @GetMapping("/{id}")
    public LibroResponse obtenerLibro(@PathVariable("id") Integer id) {
        return libroService.obtenerLibro(id);
    }

    @PostMapping
    public ResponseEntity<LibroResponse> crearLibro(
            @Valid @RequestBody LibroRequest solicitud) {

        LibroResponse creado = libroService.crearLibro(solicitud);
        URI ubicacion = URI.create("/api/libros/" + creado.getId());

        return ResponseEntity.created(ubicacion).body(creado);
    }

    @PutMapping("/{id}")
    public LibroResponse actualizarLibro(
            @PathVariable("id") Integer id,
            @Valid @RequestBody LibroRequest solicitud) {

        return libroService.actualizarLibro(id, solicitud);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarLibro(@PathVariable("id") Integer id) {
        libroService.eliminarLibro(id);
        return ResponseEntity.noContent().build();
    }
}