package com.mibsonaprendizado.exercicoterceironivelrevisaogeral.repositories;

import com.mibsonaprendizado.exercicoterceironivelrevisaogeral.model.Filme;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FilmeRepository extends JpaRepository<Filme, Long> {}
