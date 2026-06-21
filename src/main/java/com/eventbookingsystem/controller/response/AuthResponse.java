package com.eventbookingsystem.controller.response;

import com.eventbookingsystem.repository.entity.Role;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AuthResponse {
	private String token;
	private String email;
	private Role role;
}
