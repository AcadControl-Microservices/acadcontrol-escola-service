package com.acadcontrol.escola.repository;

import com.acadcontrol.escola.entity.Escola;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EscolaRepository extends JpaRepository<Escola, Long> {

    List<Escola> findByAtivaTrue();

    boolean existsByNomeAndInstituicaoId(String nome, Long instituicaoId);
}