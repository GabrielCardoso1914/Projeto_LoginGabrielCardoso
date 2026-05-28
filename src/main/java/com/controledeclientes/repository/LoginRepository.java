package com.controledeclientes.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.controledeclientes.entity.Login;

public interface LoginRepository extends JpaRepository<Login, Long> {
	Login findByUsername(String username);
	
}
