package com.bibliotecavirtual.bibliotecavirtualapi.repository;

import com.bibliotecavirtual.bibliotecavirtualapi.entity.Libro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LibroRepository extends JpaRepository<Libro, Integer> {
}