package com.acadcontrol.escola_service.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.acadcontrol.escola_service.dto.EscolaDTO;
import com.acadcontrol.escola_service.entity.Escola;
import com.acadcontrol.escola_service.service.EscolaService;

@RestController
@RequestMapping("/escolas")
public class EscolaController {

    private final EscolaService service;

    public EscolaController(EscolaService service) {
        this.service = service;
    }

    @PostMapping
    public Escola cadastrar(@RequestBody EscolaDTO dto) {
        return service.salvar(dto);
    }

    @GetMapping
    public List<Escola> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Escola buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public Escola atualizar(
            @PathVariable Long id,
            @RequestBody EscolaDTO dto) {

        return service.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}

