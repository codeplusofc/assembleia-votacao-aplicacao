package com.pauta.aplicacao.service;

import com.pauta.aplicacao.model.Pauta;
import com.pauta.aplicacao.repository.PautaRepository;
import com.pauta.aplicacao.validation.PautaValidator;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PautaService {

    private final PautaRepository pautaRepository;
    private final PautaValidator pautaValidator;

    public PautaService(PautaRepository pautaRepository, PautaValidator pautaValidator) {
        this.pautaRepository = pautaRepository;
        this.pautaValidator = pautaValidator;
    }

    public Optional<Pauta> buscarPorId(Long id) {
        return pautaRepository.findById(id);
    }

    public Pauta inserirPauta(Pauta pauta) {
        pautaValidator.validacaopauta(pauta);
        return pautaRepository.save(pauta);
    }

    public List<Pauta> buscarPautas() {
        return pautaRepository.findAll();
    }
}



