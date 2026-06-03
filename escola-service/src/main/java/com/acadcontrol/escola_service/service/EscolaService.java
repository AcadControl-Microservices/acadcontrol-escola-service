package com.acadcontrol.escola_service.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.acadcontrol.escola_service.dto.EscolaDTO;
import com.acadcontrol.escola_service.entity.Escola;
import com.acadcontrol.escola_service.repository.EscolaRepository;

@Service
public class EscolaService {

    private final EscolaRepository repository;

    public EscolaService(EscolaRepository repository) {
        this.repository = repository;
    }

    public Escola salvar(EscolaDTO dto) {

        Escola escola = new Escola();

        escola.setNome(dto.getNome());
        escola.setSigla(dto.getSigla());
        escola.setCnpj(dto.getCnpj());
        escola.setEmail(dto.getEmail());
        escola.setTelefone(dto.getTelefone());
        escola.setEndereco(dto.getEndereco());
        escola.setAtivo(true);

        return repository.save(escola);
    }

    public List<Escola> listar() {
        return repository.findAll();
    }

    public Escola buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Escola não encontrada"));
    }

    public Escola atualizar(Long id, EscolaDTO dto) {

        Escola escola = buscarPorId(id);

        escola.setNome(dto.getNome());
        escola.setSigla(dto.getSigla());
        escola.setCnpj(dto.getCnpj());
        escola.setEmail(dto.getEmail());
        escola.setTelefone(dto.getTelefone());
        escola.setEndereco(dto.getEndereco());

        return repository.save(escola);
    }

    public void deletar(Long id) {

        Escola escola = buscarPorId(id);

        repository.delete(escola);
    }
}