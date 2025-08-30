package com.biblioteca.gerenciadorbiblioteca.controller;

import com.biblioteca.gerenciadorbiblioteca.entity.Membro;
import com.biblioteca.gerenciadorbiblioteca.repository.MembroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/membros")
public class MembroController {

    @Autowired
    private MembroRepository membroRepository;

    @PostMapping
    public ResponseEntity<Membro> criarMembro(@RequestBody Membro membro) {
        Membro novoMembro = membroRepository.save(membro);
        return ResponseEntity.ok(novoMembro);
    }

    @GetMapping
    public List<Membro> listarMembros() {
        return membroRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Membro> buscarMembroPorId(@PathVariable Long id) {
        return membroRepository.findById(id)
                .map(membro -> ResponseEntity.ok(membro))
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarMembro(@PathVariable Long id) {
        if (membroRepository.existsById(id)) {
            membroRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}