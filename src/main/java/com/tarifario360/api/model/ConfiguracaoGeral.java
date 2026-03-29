package com.tarifario360.api.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document("configuracaoGeral")
public class ConfiguracaoGeral {
    @Id
    private String id;

    private List<LocalDate> festividades;
    private BigDecimal valorAlmocoExtra;
    private BigDecimal valorJantarExtra;

    private Map<String, String> horarios; // e.g. entrada/saida, check-in/out
    private boolean altaTemporadaAtiva;

    private String orcCronograma;
    private String orcPagamento;
    private String templateWhatsApp;
    private String templatePDF;

    private List<PeriodoTemporada> temporada;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class PeriodoTemporada {
        private LocalDate inicio;
        private LocalDate fim;
        private String nome;
    }
}
