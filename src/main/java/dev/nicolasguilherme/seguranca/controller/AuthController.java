package dev.nicolasguilherme.seguranca.controller;

import org.springframework.security.core.Authentication;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import dev.nicolasguilherme.seguranca.config.TokenConfig;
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
	private final PasswordEncoder passwordEncoder;
	private final AuthenticationManager authenticationManager;
	private final TokenConfig tokenConfig;

	public AuthController(UserRepository userRepository, PasswordEncoder passwordEncoder,
			AuthenticationManager authenticationManager, TokenConfig tokenConfig) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
		this.authenticationManager = authenticationManager;
		this.tokenConfig = tokenConfig;
	}

	@PostMapping("/login")
	public ResponseEntity login(@Valid @RequestBody LoginRequest request) {
		try {
			User user = userRepository.findByEmail(request.email());
			if (passwordEncoder.matches(request.password(), user.getPassword())) {
				String token = tokenConfig.generateToken(user);
				return ResponseEntity.ok(new LoginResponse(token));
			} else {
				return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
						.body(new LoginResponse("A senha do usuário está incorreta. "));
			}

		} catch (NullPointerException e) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
					.body("Ocorreu um erro, detalhes a mais sobre o erro: " + e);
		}

	}

	@PostMapping("/register")
	public ResponseEntity register(@Valid @RequestBody RegisterUserRequest request) {
		try {
			String email = request.email().trim().toLowerCase();

			if (userRepository.existsByEmail(email)) {
				throw new RuntimeException("Email já cadastrado");
			}

			User user = new User();

			user.setName(request.name());
			user.setEmail(email);
			user.setPassword(passwordEncoder.encode(request.password()));
			System.out.println(passwordEncoder.encode(request.password()));
			userRepository.save(user);

			return ResponseEntity.status(HttpStatus.CREATED)
					.body(new RegisterUserResponse(user.getName(), user.getEmail()));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.FORBIDDEN)
					.body("Ocorreu um erro, detalhes a mais sobre o erro: " + e);
		}

	}

}
