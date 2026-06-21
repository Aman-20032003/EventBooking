package com.eventbookingsystem.service;

import java.lang.System.Logger;
import java.util.List;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.eventbookingsystem.repository.entity.Booking;
import com.eventbookingsystem.repository.entity.Event;
import com.eventbookingsystem.repository.entity.User;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class NotificationService {

	@Async
	public void sendBookingConfirmation(User customer, Event event, Integer tickets) {

		log.info("Email sent to {}", customer.getEmail());
		log.info("Booking confirmed for event: {}", event.getTitle());
		log.info("Tickets booked: {}", tickets);
	}

	@Async
	public void notifyEventUpdate(List<Booking> bookings, Event event) {

		for (Booking booking : bookings) {
			log.info("Notification sent to {}", booking.getCustomer().getEmail());
			log.info("Event updated: {}", event.getTitle());
		}
	}
}
