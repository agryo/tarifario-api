package com.tarifario360.api.controller;

import com.tarifario360.api.exception.RecursoNaoEncontradoException;
import com.tarifario360.api.model.ConfiguracaoGeral;
import com.tarifario360.api.repository.ConfiguracaoGeralRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/configuracao")
public class ConfiguracaoGeralController {

    private final ConfiguracaoGeralRepository repository;

    public ConfiguracaoGeralController(ConfiguracaoGeralRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<ConfiguracaoGeral> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ConfiguracaoGeral buscar(@PathVariable String id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Configuração não encontrada: " + id));
    }

    @PostMapping
    public ConfiguracaoGeral criar(@RequestBody ConfiguracaoGeral config) {
        config.setId(null);
        return repository.save(config);
    }

    @PutMapping("/{id}")
    public ConfiguracaoGeral atualizar(@PathVariable String id, @RequestBody ConfiguracaoGeral config) {
        ConfiguracaoGeral existente = buscar(id);
        config.setId(existente.getId());
        return repository.save(config);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable String id) {
        ConfiguracaoGeral existente = buscar(id);
        repository.delete(existente);
        return ResponseEntity.noContent().build();
    }
}
