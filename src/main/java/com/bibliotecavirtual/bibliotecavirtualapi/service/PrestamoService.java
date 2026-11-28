package com.bibliotecavirtual.bibliotecavirtualapi.service;

import com.bibliotecavirtual.bibliotecavirtualapi.dto.PrestamoRequest;
import com.bibliotecavirtual.bibliotecavirtualapi.dto.PrestamoResponse;
import com.bibliotecavirtual.bibliotecavirtualapi.entity.Libro;
import com.bibliotecavirtual.bibliotecavirtualapi.entity.Prestamo;
import com.bibliotecavirtual.bibliotecavirtualapi.entity.Usuario;
import com.bibliotecavirtual.bibliotecavirtualapi.exception.RecursoNoEncontradoException;
import com.bibliotecavirtual.bibliotecavirtualapi.exception.ReglaNegocioException;
import com.bibliotecavirtual.bibliotecavirtualapi.repository.LibroRepository;
import com.bibliotecavirtual.bibliotecavirtualapi.repository.PrestamoRepository;
import com.bibliotecavirtual.bibliotecavirtualapi.repository.UsuarioRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;

@Service
public class PrestamoService {

    private final PrestamoRepository prestamoRepository;
    private final UsuarioRepository usuarioRepository;
    private final LibroRepository libroRepository;

    public PrestamoService(
            PrestamoRepository prestamoRepository,
            UsuarioRepository usuarioRepository,
            LibroRepository libroRepository) {

        this.prestamoRepository = prestamoRepository;
        this.usuarioRepository = usuarioRepository;
        this.libroRepository = libroRepository;
    }

    @Transactional(readOnly = true)
    public List<PrestamoResponse> listarPrestamos() {
        List<Prestamo> prestamos = prestamoRepository.findAll(
                Sort.by("id").descending()
        );

        List<PrestamoResponse> respuesta = new ArrayList<>();

        for (Prestamo prestamo : prestamos) {
            respuesta.add(convertirRespuesta(prestamo));
        }

        return respuesta;
    }

    @Transactional(readOnly = true)
    public PrestamoResponse obtenerPrestamo(Integer id) {
        Prestamo prestamo = prestamoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe un préstamo con el ID " + id
                ));

        return convertirRespuesta(prestamo);
    }

    @Transactional
    public PrestamoResponse crearPrestamo(PrestamoRequest solicitud) {
        LocalDate hoy = LocalDate.now(ZoneId.of("America/Bogota"));

        if (solicitud.getFechaLimite().isBefore(hoy)) {
            throw new ReglaNegocioException(
                    "La fecha límite no puede ser anterior a hoy."
            );
        }

        Usuario usuario = usuarioRepository
                .buscarParaActualizar(solicitud.getUsuarioId())
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe un usuario con el ID "
                                + solicitud.getUsuarioId()
                ));

        if (!"ACTIVO".equals(usuario.getEstado())) {
            throw new ReglaNegocioException(
                    "No se pueden registrar préstamos para un usuario inactivo."
            );
        }

        Libro libro = libroRepository.findById(solicitud.getLibroId())
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe un libro con el ID "
                                + solicitud.getLibroId()
                ));

        boolean prestado = prestamoRepository.existsByLibroIdAndEstado(
                libro.getId(), "ACTIVO"
        );

        if (prestado) {
            throw new ReglaNegocioException(
                    "El libro ya tiene un préstamo activo."
            );
        }

        Prestamo prestamo = new Prestamo();
        prestamo.setUsuario(usuario);
        prestamo.setLibro(libro);
        prestamo.setFechaPrestamo(hoy);
        prestamo.setFechaLimite(solicitud.getFechaLimite());
        prestamo.setEstado("ACTIVO");

        Prestamo guardado = prestamoRepository.saveAndFlush(prestamo);
        return convertirRespuesta(guardado);
    }

    @Transactional
    public PrestamoResponse devolverPrestamo(Integer id) {
        Prestamo prestamo = prestamoRepository.buscarParaDevolver(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe un préstamo con el ID " + id
                ));

        if (!"ACTIVO".equals(prestamo.getEstado())) {
            throw new ReglaNegocioException(
                    "El préstamo no está activo; no se puede devolver."
            );
        }

        prestamo.setEstado("DEVUELTO");
        prestamo.setFechaDevolucion(
                LocalDate.now(ZoneId.of("America/Bogota"))
        );

        Prestamo actualizado = prestamoRepository.save(prestamo);
        return convertirRespuesta(actualizado);
    }

    private PrestamoResponse convertirRespuesta(Prestamo prestamo) {
        return new PrestamoResponse(
                prestamo.getId(),
                prestamo.getUsuario().getId(),
                prestamo.getUsuario().getNombre(),
                prestamo.getLibro().getId(),
                prestamo.getLibro().getTitulo(),
                prestamo.getFechaPrestamo(),
                prestamo.getFechaLimite(),
                prestamo.getFechaDevolucion(),
                prestamo.getEstado()
        );
    }
}