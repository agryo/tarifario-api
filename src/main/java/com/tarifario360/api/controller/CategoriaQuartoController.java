package com.tarifario360.api.controller;

import com.tarifario360.api.exception.RecursoNaoEncontradoException;
import com.tarifario360.api.model.CategoriaQuarto;
import com.tarifario360.api.repository.CategoriaQuartoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categoria-quarto")
public class CategoriaQuartoController {

    private final CategoriaQuartoRepository repository;

    public CategoriaQuartoController(CategoriaQuartoRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<CategoriaQuarto> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public CategoriaQuarto buscar(@PathVariable String id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Categoria quarto não encontrada: " + id));
    }

    @PostMapping
    public CategoriaQuarto criar(@RequestBody CategoriaQuarto categoria) {
        categoria.setId(null);
        return repository.save(categoria);
    }

    @PutMapping("/{id}")
    public CategoriaQuarto atualizar(@PathVariable String id, @RequestBody CategoriaQuarto categoria) {
        CategoriaQuarto existente = buscar(id);
        categoria.setId(existente.getId());
        return repository.save(categoria);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable String id) {
        CategoriaQuarto existente = buscar(id);
        repository.delete(existente);
        return ResponseEntity.noContent().build();
    }
}
