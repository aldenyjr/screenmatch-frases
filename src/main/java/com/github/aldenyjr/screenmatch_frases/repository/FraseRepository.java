package com.github.aldenyjr.screenmatch_frases.repository;

import com.github.aldenyjr.screenmatch_frases.model.Frase;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FraseRepository extends JpaRepository<Frase, Long> {
}
