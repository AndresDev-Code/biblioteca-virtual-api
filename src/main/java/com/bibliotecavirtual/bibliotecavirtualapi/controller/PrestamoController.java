package com.bibliotecavirtual.bibliotecavirtualapi.controller;

import com.bibliotecavirtual.bibliotecavirtualapi.dto.PrestamoRequest;
import com.bibliotecavirtual.bibliotecavirtualapi.dto.PrestamoResponse;
import com.bibliotecavirtual.bibliotecavirtualapi.service.PrestamoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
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
@RequestMapping("/api/prestamos")
public class PrestamoController {

    private final PrestamoService prestamoService;

    public PrestamoController(PrestamoService prestamoService) {
        this.prestamoService = prestamoService;
    }

    @GetMapping
    public List<PrestamoResponse> listarPrestamos() {
        return prestamoService.listarPrestamos();
    }

    @GetMapping("/{id}")
    public PrestamoResponse obtenerPrestamo(@PathVariable("id") Integer id) {
        return prestamoService.obtenerPrestamo(id);
    }

    @PostMapping
    public ResponseEntity<PrestamoResponse> crearPrestamo(
            @Valid @RequestBody PrestamoRequest solicitud) {

        PrestamoResponse creado = prestamoService.crearPrestamo(solicitud);
        URI ubicacion = URI.create("/api/prestamos/" + creado.getId());

        return ResponseEntity.created(ubicacion).body(creado);
    }

    @PutMapping("/{id}/devolucion")
    public PrestamoResponse devolverPrestamo(
            @PathVariable("id") Integer id) {

        return prestamoService.devolverPrestamo(id);
    }
}
