package com.bibliotecavirtual.bibliotecavirtualapi.repository;

import com.bibliotecavirtual.bibliotecavirtualapi.entity.Prestamo;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface PrestamoRepository extends JpaRepository<Prestamo, Integer> {

    boolean existsByLibroIdAndEstado(Integer libroId, String estado);

    boolean existsByUsuarioIdAndEstado(Integer usuarioId, String estado);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT p FROM Prestamo p WHERE p.id = :id")
    Optional<Prestamo> buscarParaDevolver(@Param("id") Integer id);
}