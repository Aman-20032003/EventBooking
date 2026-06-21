package com.eventbookingsystem.config;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.eventbookingsystem.repository.entity.User;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

	private final String SECRET = "mySecretKeyForEventBookingApplication123456789123456";

	private Key getKey() {
		return (Key) Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));
	}

	public String generateToken(User user) {

		Date now = new Date();
		Date expiry = new Date(System.currentTimeMillis() + 86400000); // 24 hours

		return Jwts.builder().subject(user.getEmail()).claim("role", user.getRole().name()).issuedAt(now)
				.expiration(expiry).signWith((java.security.Key) getKey()).compact();
	}

	public String extractEmail(String token) {

		return Jwts.parser().verifyWith((SecretKey) getKey()).build().parseSignedClaims(token).getPayload()
				.getSubject();
	}

	public boolean validateToken(String token, UserDetails userDetails) {

		String email = extractEmail(token);

		return email.equals(userDetails.getUsername());
	}
}
