package com.controledeclientes.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.controledeclientes.entity.Produtos;

public interface ProdutosRepository extends JpaRepository<Produtos, Long> {
}