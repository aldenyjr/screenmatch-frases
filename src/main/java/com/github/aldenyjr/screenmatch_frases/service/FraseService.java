package com.github.aldenyjr.screenmatch_frases.service;

import com.github.aldenyjr.screenmatch_frases.dto.FraseResponse;
import com.github.aldenyjr.screenmatch_frases.model.Frase;
import com.github.aldenyjr.screenmatch_frases.repository.FraseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Random;

@Service
public class FraseService {

    @Autowired
    private FraseRepository fraseRepository;

    public FraseResponse obterFraseAleatoria() {
        List<Frase> frases = fraseRepository.findAll();
        Optional<Frase> frase = frases.stream().skip(new Random().nextInt(frases.size())).findFirst();
        if (frase.isPresent()) {
            Frase f = frase.get();
            return new FraseResponse(f.getTitulo(), f.getFrase(), f.getPersonagem(), f.getPoster());
        } else {
            return null;
        }
    }
}
