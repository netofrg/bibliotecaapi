package com.biblioteca.gerenciadorbiblioteca.repository;

import com.biblioteca.gerenciadorbiblioteca.entity.Autor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AutorRepository extends JpaRepository<Autor, Long> {
}