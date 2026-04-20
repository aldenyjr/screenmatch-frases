package com.github.aldenyjr.screenmatch_frases.controller;

import com.github.aldenyjr.screenmatch_frases.dto.FraseResponse;
import com.github.aldenyjr.screenmatch_frases.service.FraseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/series")
public class FraseController {

    @Autowired
    private FraseService fraseService;

    @GetMapping("/frases")
    public FraseResponse obterFraseAleatoria() {
        return fraseService.obterFraseAleatoria();
    }
}
