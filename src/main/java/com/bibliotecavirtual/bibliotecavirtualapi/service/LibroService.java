package com.bibliotecavirtual.bibliotecavirtualapi.service;

import com.bibliotecavirtual.bibliotecavirtualapi.dto.LibroRequest;
import com.bibliotecavirtual.bibliotecavirtualapi.dto.LibroResponse;
import com.bibliotecavirtual.bibliotecavirtualapi.entity.Libro;
import com.bibliotecavirtual.bibliotecavirtualapi.exception.RecursoNoEncontradoException;
import com.bibliotecavirtual.bibliotecavirtualapi.repository.LibroRepository;
import com.bibliotecavirtual.bibliotecavirtualapi.repository.PrestamoRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Service
public class LibroService {

    private final LibroRepository libroRepository;
    private final PrestamoRepository prestamoRepository;

    public LibroService(
            LibroRepository libroRepository,
            PrestamoRepository prestamoRepository) {

        this.libroRepository = libroRepository;
        this.prestamoRepository = prestamoRepository;
    }

    @Transactional(readOnly = true)
    public List<LibroResponse> listarLibros() {
        List<Libro> libros = libroRepository.findAll(Sort.by("id"));
        List<LibroResponse> respuesta = new ArrayList<>();

        for (Libro libro : libros) {
            respuesta.add(convertirRespuesta(libro));
        }

        return respuesta;
    }

    @Transactional(readOnly = true)
    public LibroResponse obtenerLibro(Integer id) {
        Libro libro = buscarLibro(id);
        return convertirRespuesta(libro);
    }

    @Transactional
    public LibroResponse crearLibro(LibroRequest solicitud) {
        Libro libro = new Libro();
        asignarDatos(libro, solicitud);

        Libro guardado = libroRepository.saveAndFlush(libro);
        return convertirRespuesta(guardado);
    }

    @Transactional
    public LibroResponse actualizarLibro(Integer id, LibroRequest solicitud) {
        Libro libro = buscarLibro(id);
        asignarDatos(libro, solicitud);

        Libro actualizado = libroRepository.saveAndFlush(libro);
        return convertirRespuesta(actualizado);
    }

    @Transactional
    public void eliminarLibro(Integer id) {
        Libro libro = buscarLibro(id);

        libroRepository.delete(libro);
        libroRepository.flush();
    }

    private Libro buscarLibro(Integer id) {
        return libroRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe un libro con el ID " + id
                ));
    }

    private void asignarDatos(Libro libro, LibroRequest solicitud) {
        libro.setTitulo(solicitud.getTitulo().strip());
        libro.setAutor(solicitud.getAutor().strip());

        String isbn = limpiarOpcional(solicitud.getIsbn());

        if (isbn != null) {
            isbn = isbn.toUpperCase(Locale.ROOT);
        }

        libro.setIsbn(isbn);
        libro.setCategoria(limpiarOpcional(solicitud.getCategoria()));
        libro.setPortada(limpiarOpcional(solicitud.getPortada()));
    }

    private String limpiarOpcional(String valor) {
        if (valor == null || valor.isBlank()) {
            return null;
        }

        return valor.strip();
    }

    private LibroResponse convertirRespuesta(Libro libro) {
        boolean prestado = prestamoRepository.existsByLibroIdAndEstado(
                libro.getId(), "ACTIVO"
        );

        String estado = prestado ? "PRESTADO" : "DISPONIBLE";

        return new LibroResponse(
                libro.getId(),
                libro.getTitulo(),
                libro.getAutor(),
                libro.getIsbn(),
                libro.getCategoria(),
                libro.getPortada(),
                estado
        );
    }
}