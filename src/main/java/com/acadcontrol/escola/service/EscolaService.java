package com.acadcontrol.escola.service;

import com.acadcontrol.escola.dto.EscolaRequest;
import com.acadcontrol.escola.dto.EscolaResponse;
import com.acadcontrol.escola.entity.Escola;
import com.acadcontrol.escola.repository.EscolaRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EscolaService {

    private final EscolaRepository escolaRepository;

    public EscolaService(EscolaRepository escolaRepository) {
        this.escolaRepository = escolaRepository;
    }

    public EscolaResponse criar(EscolaRequest request) {

        if (escolaRepository.existsByNomeAndInstituicaoId(request.getNome(), request.getInstituicaoId())) {
            throw new RuntimeException("Já existe uma escola com esse nome para esta instituição");
        }

        Escola escola = new Escola();
        escola.setNome(request.getNome());
        escola.setCoordenadorResponsavel(request.getCoordenadorResponsavel());
        escola.setInstituicaoId(request.getInstituicaoId());
        escola.setAtiva(true);

        Escola salva = escolaRepository.save(escola);

        return toResponse(salva);
    }

    public List<EscolaResponse> listar() {
        return escolaRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<EscolaResponse> listarAtivas() {
        return escolaRepository.findByAtivaTrue()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public EscolaResponse buscarPorId(Long id) {
        Escola escola = escolaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Escola não encontrada"));

        return toResponse(escola);
    }

    public EscolaResponse atualizar(Long id, EscolaRequest request) {
        Escola escola = escolaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Escola não encontrada"));

        escola.setNome(request.getNome());
        escola.setCoordenadorResponsavel(request.getCoordenadorResponsavel());
        escola.setInstituicaoId(request.getInstituicaoId());

        Escola atualizada = escolaRepository.save(escola);

        return toResponse(atualizada);
    }

    public void inativar(Long id) {
        Escola escola = escolaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Escola não encontrada"));

        escola.setAtiva(false);
        escolaRepository.save(escola);
    }

    private EscolaResponse toResponse(Escola escola) {
        return new EscolaResponse(
                escola.getId(),
                escola.getNome(),
                escola.getCoordenadorResponsavel(),
                escola.getInstituicaoId(),
                escola.getAtiva()
        );
    }
}