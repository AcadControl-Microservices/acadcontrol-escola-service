package com.acadcontrol.escola.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "escola", schema = "escola")
public class Escola {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(name = "coordenador_responsavel", nullable = false)
    private String coordenadorResponsavel;

    @Column(name = "instituicao_id", nullable = false)
    private Long instituicaoId;

    @Column(nullable = false)
    private Boolean ativa = true;

    public Escola() {
    }

    public Escola(Long id, String nome, String coordenadorResponsavel, Long instituicaoId, Boolean ativa) {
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

    public void setId(Long id) {
        this.id = id;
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

    public void setAtiva(Boolean ativa) {
        this.ativa = ativa;
    }
}