package com.acadcontrol.escola.controller;

import com.acadcontrol.escola.dto.EscolaRequest;
import com.acadcontrol.escola.dto.EscolaResponse;
import com.acadcontrol.escola.service.EscolaService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/escolas")
public class EscolaController {

    private final EscolaService escolaService;

    public EscolaController(EscolaService escolaService) {
        this.escolaService = escolaService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EscolaResponse criar(@RequestBody @Valid EscolaRequest request) {
        return escolaService.criar(request);
    }

    @GetMapping
    public List<EscolaResponse> listar() {
        return escolaService.listar();
    }

    @GetMapping("/ativas")
    public List<EscolaResponse> listarAtivas() {
        return escolaService.listarAtivas();
    }

    @GetMapping("/{id}")
    public EscolaResponse buscarPorId(@PathVariable Long id) {
        return escolaService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public EscolaResponse atualizar(@PathVariable Long id, @RequestBody @Valid EscolaRequest request) {
        return escolaService.atualizar(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void inativar(@PathVariable Long id) {
        escolaService.inativar(id);
    }
}