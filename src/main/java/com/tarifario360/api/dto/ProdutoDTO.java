package com.tarifario360.api.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class ProdutoDTO {
    private String codigo;
    private String nome;
    private String unidadeMedida;
    private int estoqueMinimo;
    private List<LoteDTO> lotes;

    @Data
    @Builder
    public static class LoteDTO {
        private int quantidadeAtual;
        private String dataVencimento;
    }
}
