package com.bibliotecavirtual.bibliotecavirtualapi.service;

import com.bibliotecavirtual.bibliotecavirtualapi.dto.UsuarioRequest;
import com.bibliotecavirtual.bibliotecavirtualapi.dto.UsuarioResponse;
import com.bibliotecavirtual.bibliotecavirtualapi.entity.Usuario;
import com.bibliotecavirtual.bibliotecavirtualapi.exception.RecursoNoEncontradoException;
import com.bibliotecavirtual.bibliotecavirtualapi.exception.ReglaNegocioException;
import com.bibliotecavirtual.bibliotecavirtualapi.repository.PrestamoRepository;
import com.bibliotecavirtual.bibliotecavirtualapi.repository.UsuarioRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PrestamoRepository prestamoRepository;

    public UsuarioService(
            UsuarioRepository usuarioRepository,
            PrestamoRepository prestamoRepository) {

        this.usuarioRepository = usuarioRepository;
        this.prestamoRepository = prestamoRepository;
    }

    @Transactional(readOnly = true)
    public List<UsuarioResponse> listarUsuarios() {
        List<Usuario> usuarios = usuarioRepository.findAll(Sort.by("id"));
        List<UsuarioResponse> respuesta = new ArrayList<>();

        for (Usuario usuario : usuarios) {
            respuesta.add(convertirRespuesta(usuario));
        }

        return respuesta;
    }

    @Transactional(readOnly = true)
    public UsuarioResponse obtenerUsuario(Integer id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe un usuario con el ID " + id
                ));

        return convertirRespuesta(usuario);
    }

    @Transactional
    public UsuarioResponse crearUsuario(UsuarioRequest solicitud) {
        Usuario usuario = new Usuario();
        asignarDatos(usuario, solicitud);

        Usuario guardado = usuarioRepository.saveAndFlush(usuario);
        return convertirRespuesta(guardado);
    }

    @Transactional
    public UsuarioResponse actualizarUsuario(
            Integer id, UsuarioRequest solicitud) {

        Usuario usuario = buscarParaActualizar(id);

        if ("INACTIVO".equals(solicitud.getEstado())) {
            boolean tienePrestamos = prestamoRepository
                    .existsByUsuarioIdAndEstado(id, "ACTIVO");

            if (tienePrestamos) {
                throw new ReglaNegocioException(
                        "No se puede desactivar un usuario con préstamos activos."
                );
            }
        }

        asignarDatos(usuario, solicitud);

        Usuario actualizado = usuarioRepository.saveAndFlush(usuario);
        return convertirRespuesta(actualizado);
    }

    @Transactional
    public void eliminarUsuario(Integer id) {
        Usuario usuario = buscarParaActualizar(id);

        usuarioRepository.delete(usuario);
        usuarioRepository.flush();
    }

    private Usuario buscarParaActualizar(Integer id) {
        return usuarioRepository.buscarParaActualizar(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe un usuario con el ID " + id
                ));
    }

    private void asignarDatos(Usuario usuario, UsuarioRequest solicitud) {
        usuario.setNombre(solicitud.getNombre().strip());
        usuario.setCorreo(
                solicitud.getCorreo().strip().toLowerCase(Locale.ROOT)
        );
        usuario.setRol(solicitud.getRol());
        usuario.setEstado(solicitud.getEstado());
    }

    private UsuarioResponse convertirRespuesta(Usuario usuario) {
        return new UsuarioResponse(
                usuario.getId(),
                usuario.getNombre(),
                usuario.getCorreo(),
                usuario.getRol(),
                usuario.getEstado()
        );
    }
}