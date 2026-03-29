package com.tarifario360.api.service;

import com.tarifario360.api.exception.RecursoNaoEncontradoException;
import com.tarifario360.api.model.ConfiguracaoGeral;
import com.tarifario360.api.repository.ConfiguracaoGeralRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class TarifaService {

    private final ConfiguracaoGeralRepository configuracaoGeralRepository;

    public TarifaService(ConfiguracaoGeralRepository configuracaoGeralRepository) {
        this.configuracaoGeralRepository = configuracaoGeralRepository;
    }

    public boolean isAltaTemporada(LocalDate data) {
        ConfiguracaoGeral config = configuracaoGeralRepository.findAll().stream().findFirst()
                .orElseThrow(() -> new RecursoNaoEncontradoException("Configuração geral não encontrada"));

        if (config.getTemporada() == null || config.getTemporada().isEmpty()) {
            return config.isAltaTemporadaAtiva();
        }

        return config.getTemporada().stream()
                .anyMatch(p -> !data.isBefore(p.getInicio()) && !data.isAfter(p.getFim()));
    }
}
