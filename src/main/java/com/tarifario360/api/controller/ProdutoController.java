package com.tarifario360.api.controller;

import com.tarifario360.api.dto.ProdutoDTO;
import com.tarifario360.api.exception.RecursoNaoEncontradoException;
import com.tarifario360.api.model.Produto;
import com.tarifario360.api.service.EstoqueService;
import com.tarifario360.api.repository.ProdutoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {

    private final ProdutoRepository produtoRepository;
    private final EstoqueService estoqueService;

    public ProdutoController(ProdutoRepository produtoRepository, EstoqueService estoqueService) {
        this.produtoRepository = produtoRepository;
        this.estoqueService = estoqueService;
    }

    @GetMapping
    public List<ProdutoDTO> listar() {
        return produtoRepository.findAll().stream().map(ProdutoController::mapToDTO).collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ProdutoDTO buscar(@PathVariable String id) {
        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Produto não encontrado: " + id));
        return mapToDTO(produto);
    }

    @PostMapping
    public Produto criar(@RequestBody Produto produto) {
        produto.setId(null);
        return produtoRepository.save(produto);
    }

    @PutMapping("/{id}")
    public Produto atualizar(@PathVariable String id, @RequestBody Produto produto) {
        Produto existente = produtoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Produto não encontrado: " + id));
        produto.setId(existente.getId());
        return produtoRepository.save(produto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable String id) {
        Produto existente = produtoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Produto não encontrado: " + id));
        produtoRepository.delete(existente);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/consumir")
    public ProdutoDTO consumirEstoque(@PathVariable String id, @RequestParam int quantidade) {
        Produto produto = estoqueService.consumirEstoqueFEFO(id, quantidade);
        return mapToDTO(produto);
    }

    private static ProdutoDTO mapToDTO(Produto produto) {
        return ProdutoDTO.builder()
                .codigo(produto.getCodigo())
                .nome(produto.getNome())
                .unidadeMedida(produto.getUnidadeMedida())
                .estoqueMinimo(produto.getEstoqueMinimo())
                .lotes(produto.getLotes().stream().map(l -> ProdutoDTO.LoteDTO.builder()
                        .quantidadeAtual(l.getQuantidadeAtual())
                        .dataVencimento(l.getDataVencimento() != null ? l.getDataVencimento().toString() : null)
                        .build())
                        .collect(Collectors.toList()))
                .build();
    }
}
