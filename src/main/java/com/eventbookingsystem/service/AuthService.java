package com.eventbookingsystem.service;

import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.eventbookingsystem.config.JwtService;
import com.eventbookingsystem.controller.request.LoginRequest;
import com.eventbookingsystem.controller.request.RegisterRequest;
import com.eventbookingsystem.controller.response.AuthResponse;
import com.eventbookingsystem.repository.UserRepository;
import com.eventbookingsystem.repository.entity.User;

@Service
public class AuthService {

	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	private final JwtService jwtService;

	public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
		this.jwtService = jwtService;
	}

	public ResponseEntity<AuthResponse> register(RegisterRequest request) {

		if (userRepository.existsByEmail(request.getEmail())) {
			throw new RuntimeException("Email already exists");
		}

		User user = new User();
		user.setName(request.getName());
		user.setEmail(request.getEmail());
		user.setPassword(passwordEncoder.encode(request.getPassword()));
		user.setRole(request.getRole());

		userRepository.save(user);

		String token = jwtService.generateToken(user);

		return ResponseEntity.ok(new AuthResponse(token, user.getEmail(), user.getRole()));
	}

	public ResponseEntity<AuthResponse> login(LoginRequest request) {

	        User user = userRepository.findByEmail(request.getEmail());
	        		if(user==null) {
	        		 throw	new RuntimeException("Invalid email or password");}
	             
	        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
	            throw new RuntimeException("Invalid email or password");
	        }

	        String token = jwtService.generateToken(user);

	        return ResponseEntity.ok(new AuthResponse(token, user.getEmail(), user.getRole()));
	    }
}


