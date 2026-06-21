package com.eventbookingsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.eventbookingsystem.repository.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
	User findByEmail(String email);

	boolean existsByEmail(String email);

}
