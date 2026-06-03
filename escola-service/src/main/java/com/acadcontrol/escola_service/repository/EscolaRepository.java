package com.acadcontrol.escola_service.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.acadcontrol.escola_service.entity.Escola;

@Repository
public interface EscolaRepository extends JpaRepository<Escola, Long> {

    Optional<Escola> findByEmail(String email);

    Optional<Escola> findByCnpj(String cnpj);

}