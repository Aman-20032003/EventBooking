package com.eventbookingsystem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.eventbookingsystem.repository.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {

	List<Booking> findByEventId(Long eventId);

	List<Booking> findByCustomerId(Long customerId);
}
