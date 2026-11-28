package com.bibliotecavirtual.bibliotecavirtualapi.controller;

import com.bibliotecavirtual.bibliotecavirtualapi.dto.UsuarioRequest;
import com.bibliotecavirtual.bibliotecavirtualapi.dto.UsuarioResponse;
import com.bibliotecavirtual.bibliotecavirtualapi.service.UsuarioService;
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
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public List<UsuarioResponse> listarUsuarios() {
        return usuarioService.listarUsuarios();
    }

    @GetMapping("/{id}")
    public UsuarioResponse obtenerUsuario(@PathVariable("id") Integer id) {
        return usuarioService.obtenerUsuario(id);
    }

    @PostMapping
    public ResponseEntity<UsuarioResponse> crearUsuario(
            @Valid @RequestBody UsuarioRequest solicitud) {

        UsuarioResponse creado = usuarioService.crearUsuario(solicitud);
        URI ubicacion = URI.create("/api/usuarios/" + creado.getId());

        return ResponseEntity.created(ubicacion).body(creado);
    }

    @PutMapping("/{id}")
    public UsuarioResponse actualizarUsuario(
            @PathVariable("id") Integer id,
            @Valid @RequestBody UsuarioRequest solicitud) {

        return usuarioService.actualizarUsuario(id, solicitud);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarUsuario(
            @PathVariable("id") Integer id) {

        usuarioService.eliminarUsuario(id);
        return ResponseEntity.noContent().build();
    }
}