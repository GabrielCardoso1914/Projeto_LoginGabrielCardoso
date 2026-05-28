package com.controledeclientes.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.controledeclientes.entity.Produtos;
import com.controledeclientes.repository.ProdutosRepository;

@Service
public class ProdutosService {

	@Autowired
	private ProdutosRepository repository;

	// listar todos
	public List<Produtos> listar() {
		return repository.findAll();
	}

	// buscar por id
	public Optional<Produtos> buscarPorId(Long id) {
		return repository.findById(id);
	}

	// salvar produto
	public Produtos salvar(Produtos produto) {
		return repository.save(produto);
	}

	// deletar
	public void deletar(Long id) {
		repository.deleteById(id);
	}
}
