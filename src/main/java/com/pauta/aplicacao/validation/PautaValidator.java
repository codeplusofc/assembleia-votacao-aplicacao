package com.pauta.aplicacao.validation;

import com.pauta.aplicacao.model.Pauta;
import com.pauta.aplicacao.repository.PautaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

public class PautaValidator {
    @Autowired
    PautaRepository pautaRepository;

    public Pauta validacaopauta(Pauta pauta) {
        pauta.setNome(pauta.getNome().trim());

        if (pauta.getNome() == null || pauta.getNome().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "O nome da pauta deve ter entre 3 e 100 caracteres");
        }
        if (pauta.getNome().length() < 3 || pauta.getNome().length() > 100) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "O nome da pauta deve ter entre 3 e 100 caracteres");
        }
        if (pautaRepository.existsByNome((pauta.getNome()))) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Já existe uma Pauta com este nome"
            );
        }
        return pautaRepository.save(pauta);
    }
}
