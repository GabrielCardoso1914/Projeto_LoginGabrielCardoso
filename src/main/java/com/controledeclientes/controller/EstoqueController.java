package com.controledeclientes.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.controledeclientes.entity.Estoque;
import com.controledeclientes.service.EstoqueService;


@RestController
@RequestMapping("/estoque")
@CrossOrigin("*")
public class EstoqueController {

    @Autowired
    private EstoqueService service;

    @PostMapping
    public Estoque salvar(@RequestBody Estoque estoque) {
        return service.salvar(estoque);
    }

    @GetMapping
    public List<Estoque> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Estoque buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PutMapping
    public Estoque atualizar(@RequestBody Estoque estoque) {
        return service.atualizar(estoque);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}