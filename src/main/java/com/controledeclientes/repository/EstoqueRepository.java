package com.controledeclientes.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.controledeclientes.entity.Estoque;



public interface EstoqueRepository extends JpaRepository<Estoque, Long> {

}