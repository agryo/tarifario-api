package com.tarifario360.api.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document("categoriaQuarto")
public class CategoriaQuarto {
    @Id
    private String id;

    private String nome;
    private List<String> unidadesHabitacionais;
    private int capacidade;

    private BigDecimal precoAltaTemporada;
    private BigDecimal precoBaixaTemporada;
    private BigDecimal precoComCafe;
    private BigDecimal precoSemCafe;

    private List<String> comodidades;
}
