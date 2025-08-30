package com.biblioteca.gerenciadorbiblioteca.repository;

import com.biblioteca.gerenciadorbiblioteca.entity.Membro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MembroRepository extends JpaRepository<Membro, Long> {
}