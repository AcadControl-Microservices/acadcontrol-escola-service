package com.acadcontrol.escola.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class EscolaRequest {

    @NotBlank
    private String nome;

    @NotBlank
    private String coordenadorResponsavel;

    @NotNull
    private Long instituicaoId;

    public String getNome() {
        return nome;
    }

    public String getCoordenadorResponsavel() {
        return coordenadorResponsavel;
    }

    public Long getInstituicaoId() {
        return instituicaoId;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCoordenadorResponsavel(String coordenadorResponsavel) {
        this.coordenadorResponsavel = coordenadorResponsavel;
    }

    public void setInstituicaoId(Long instituicaoId) {
        this.instituicaoId = instituicaoId;
    }
}