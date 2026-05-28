package com.controledeclientes.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.controledeclientes.entity.Login;
import com.controledeclientes.service.LoginService;

@RestController
@RequestMapping("/users")
public class LoginController {

	@Autowired
	private LoginService service;

	// cadastrar usuário
	@PostMapping
	public Login salvar(@RequestBody Login login) {
		return service.salvar(login);
	}

	@PostMapping("/login")
	public ResponseEntity<Login> authenticate(@RequestBody Login loginDetails) {
		Login authenticatedUser = service.authenticate(loginDetails.getUsername(), loginDetails.getPassword());

		if (authenticatedUser != null) {
			authenticatedUser.setPassword(null);
			return ResponseEntity.ok(authenticatedUser);
		}
		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
	}
}
