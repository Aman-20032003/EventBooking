package com.eventbookingsystem.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.eventbookingsystem.controller.request.BookEventRequest;
import com.eventbookingsystem.controller.request.GetBookingsByEventRequest;
import com.eventbookingsystem.controller.response.EventResponse;
import com.eventbookingsystem.repository.entity.Booking;
import com.eventbookingsystem.repository.entity.User;
import com.eventbookingsystem.service.BookingService;

@RestController
@RequestMapping("/bookings")
public class BookingController {

	private final BookingService bookingService;

	public BookingController(BookingService bookingService) {
		this.bookingService = bookingService;

	}

	@PostMapping("/{eventId}")
	@PreAuthorize("hasRole('CUSTOMER')")
	public ResponseEntity<EventResponse> bookEvent(@RequestBody BookEventRequest request,
			Authentication authentication) {

		return bookingService.bookEvent(request);
	}

	@GetMapping("/event/{eventId}")
	@PreAuthorize("hasRole('ORGANIZER')")
	public List<Booking> getBookingsByEvent(GetBookingsByEventRequest bookingsByEventRequest) {
		return bookingService.getBookingsByEvent(bookingsByEventRequest);
	}
}