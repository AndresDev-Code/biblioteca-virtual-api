package com.bibliotecavirtual.bibliotecavirtualapi.exception;

import org.hibernate.exception.ConstraintViolationException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> manejarValidacion(
            MethodArgumentNotValidException exception) {

        Map<String, String> errores = new LinkedHashMap<>();

        for (FieldError error : exception.getBindingResult().getFieldErrors()) {
            errores.putIfAbsent(
                    error.getField(),
                    error.getDefaultMessage()
            );
        }

        return ResponseEntity.badRequest().body(errores);
    }

    @ExceptionHandler(RecursoNoEncontradoException.class)
    public ResponseEntity<Map<String, String>> manejarNoEncontrado(
            RecursoNoEncontradoException exception) {

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("mensaje", exception.getMessage()));
    }

    @ExceptionHandler(ReglaNegocioException.class)
    public ResponseEntity<Map<String, String>> manejarReglaNegocio(
            ReglaNegocioException exception) {

        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(Map.of("mensaje", exception.getMessage()));
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Map<String, String>> manejarConflictoDeDatos(
            DataIntegrityViolationException exception) {

        String mensaje = "La operación entra en conflicto con los datos existentes.";

        Throwable causa = exception;

        while (causa != null) {
            if (causa instanceof ConstraintViolationException error) {
                String restriccion = error.getConstraintName();

                if ("uq_usuario_correo_normalizado".equals(restriccion)) {
                    mensaje = "Ya existe un usuario con ese correo.";
                } else if ("uq_libro_isbn".equals(restriccion)) {
                    mensaje = "Ya existe un libro con ese ISBN.";
                } else if ("uq_prestamo_libro_activo".equals(restriccion)) {
                    mensaje = "El libro ya tiene un préstamo activo.";
                } else if ("fk_prestamo_libro".equals(restriccion)
                        || "fk_prestamo_usuario".equals(restriccion)) {
                    mensaje = "La operación no es posible por la relación "
                            + "entre préstamos, libros y usuarios.";
                }

                break;
            }

            causa = causa.getCause();
        }

        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(Map.of("mensaje", mensaje));
    }
}