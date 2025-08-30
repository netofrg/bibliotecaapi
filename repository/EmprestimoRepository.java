package com.biblioteca.gerenciadorbiblioteca.repository;

import com.biblioteca.gerenciadorbiblioteca.entity.Emprestimo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmprestimoRepository extends JpaRepository<Emprestimo, Long> {
}