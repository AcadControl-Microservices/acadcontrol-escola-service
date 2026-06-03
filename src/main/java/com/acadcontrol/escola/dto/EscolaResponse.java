package com.acadcontrol.escola.dto;

public class EscolaResponse {

    private Long id;
    private String nome;
    private String coordenadorResponsavel;
    private Long instituicaoId;
    private Boolean ativa;

    public EscolaResponse(Long id, String nome, String coordenadorResponsavel, Long instituicaoId, Boolean ativa) {
        this.id = id;
        this.nome = nome;
        this.coordenadorResponsavel = coordenadorResponsavel;
        this.instituicaoId = instituicaoId;
        this.ativa = ativa;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getCoordenadorResponsavel() {
        return coordenadorResponsavel;
    }

    public Long getInstituicaoId() {
        return instituicaoId;
    }

    public Boolean getAtiva() {
        return ativa;
    }
}