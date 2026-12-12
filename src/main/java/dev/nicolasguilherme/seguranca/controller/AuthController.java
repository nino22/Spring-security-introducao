package dev.nicolasguilherme.seguranca.controller;


import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import dev.nicolasguilherme.seguranca.dto.request.LoginRequest;
import dev.nicolasguilherme.seguranca.dto.request.RegisterUserRequest;
import dev.nicolasguilherme.seguranca.dto.response.LoginResponse;
import dev.nicolasguilherme.seguranca.dto.response.RegisterUserResponse;
import dev.nicolasguilherme.seguranca.entity.User;
import dev.nicolasguilherme.seguranca.repository.UserRepository;
import jakarta.validation.Valid;

// A parte mais especial
@RestController
@RequestMapping("/auth")
public class AuthController {

	
	private final UserRepository userRepository;
	
	public AuthController(UserRepository userRepository) {
		this.userRepository = userRepository;
	}
	
	@PostMapping("/login")
	public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
		return null;
	}
	
	public ResponseEntity<RegisterUserResponse> register(@Valid @RequestBody RegisterUserRequest request) {
		User newUser = new User();
		newUser.setPassword(request.password());
		newUser.setEmail(request.email());
		newUser.setName(request.name());
		
		userRepository.save(newUser);
		
		return ResponseEntity.status(HttpStatus.CREATED).body(new RegisterUserResponse(newUser.getName(), newUser.getEmail()));
	}
	
}
