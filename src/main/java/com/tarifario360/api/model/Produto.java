package com.tarifario360.api.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document("produto")
public class Produto {
    @Id
    private String id;

    private String codigo;
    private String nome;
    private String unidadeMedida;
    private int estoqueMinimo;

    @Builder.Default
    private List<Lote> lotes = new ArrayList<>();

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Lote {
        private String id;
        private int quantidadeOriginal;
        private int quantidadeAtual;
        private java.time.LocalDate dataVencimento;
        private java.time.LocalDate dataCompra;
        private String localCompra;
        private java.math.BigDecimal precoCusto;
    }
}
