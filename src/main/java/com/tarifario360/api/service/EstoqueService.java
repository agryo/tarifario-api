package com.tarifario360.api.service;

import com.tarifario360.api.exception.EstoqueInsuficienteException;
import com.tarifario360.api.exception.RecursoNaoEncontradoException;
import com.tarifario360.api.model.Produto;
import com.tarifario360.api.model.Produto.Lote;
import com.tarifario360.api.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
public class EstoqueService {

    private final ProdutoRepository produtoRepository;

    public EstoqueService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public Produto buscarProduto(String produtoId) {
        return produtoRepository.findById(produtoId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Produto nao encontrado: " + produtoId));
    }

    public Produto salvarProduto(Produto produto) {
        return produtoRepository.save(produto);
    }

    public Produto adicionarLote(String produtoId, Lote lote) {
        Produto produto = buscarProduto(produtoId);
        produto.getLotes().add(lote);
        return produtoRepository.save(produto);
    }

    public Produto consumirEstoqueFEFO(String produtoId, int quantidade) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade deve ser maior que zero");
        }

        Produto produto = buscarProduto(produtoId);

        int totalDisponivel = produto.getLotes().stream().mapToInt(Lote::getQuantidadeAtual).sum();
        if (quantidade > totalDisponivel) {
            throw new EstoqueInsuficienteException(
                    String.format("Estoque insuficiente para produto %s: solicitado %d, disponivel %d", produtoId, quantidade, totalDisponivel));
        }

        List<Lote> lotesOrdenados = produto.getLotes().stream()
                .sorted(Comparator.comparing(Lote::getDataVencimento))
                .toList();

        int restante = quantidade;
        for (Lote lote : lotesOrdenados) {
            if (restante <= 0) break;

            int quantidadeNoLote = lote.getQuantidadeAtual();
            if (quantidadeNoLote <= 0) continue;

            int consumir = Math.min(quantidadeNoLote, restante);
            lote.setQuantidadeAtual(quantidadeNoLote - consumir);
            restante -= consumir;
        }

        if (restante > 0) {
            throw new EstoqueInsuficienteException("Falha ao consumir estoque FEFO: quantidade restante " + restante);
        }

        produtoRepository.save(produto);
        return produto;
    }
}
