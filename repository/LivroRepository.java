package com.biblioteca.gerenciadorbiblioteca.repository;

import com.biblioteca.gerenciadorbiblioteca.entity.Livro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivroRepository extends JpaRepository<Livro, Long> {
}