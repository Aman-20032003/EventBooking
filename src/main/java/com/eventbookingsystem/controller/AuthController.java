package com.eventbookingsystem.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.eventbookingsystem.controller.request.LoginRequest;
import com.eventbookingsystem.controller.request.RegisterRequest;
import com.eventbookingsystem.controller.response.AuthResponse;
import com.eventbookingsystem.service.AuthService;

@RestController
@RequestMapping("/auth")
public class AuthController {
	private AuthService authService;

	@PostMapping("/register")
	public ResponseEntity<AuthResponse> register(RegisterRequest registerRequest) {
		return authService.register(registerRequest);
	}

	@PostMapping("/login")
	public ResponseEntity<AuthResponse> login(LoginRequest loginRequest) {
		return authService.login(loginRequest);
	}

}
