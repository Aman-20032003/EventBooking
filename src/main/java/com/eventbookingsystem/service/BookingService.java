package com.eventbookingsystem.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.eventbookingsystem.controller.request.BookEventRequest;
import com.eventbookingsystem.controller.request.GetBookingsByEventRequest;
import com.eventbookingsystem.controller.response.EventResponse;
import com.eventbookingsystem.repository.BookingRepository;
import com.eventbookingsystem.repository.EventRepository;
import com.eventbookingsystem.repository.entity.Booking;
import com.eventbookingsystem.repository.entity.Event;
import com.eventbookingsystem.repository.entity.User;

@Service
public class BookingService {

	private final BookingRepository bookingRepository;
	private final EventRepository eventRepository;
	private final NotificationService notificationService;

	public BookingService(BookingRepository bookingRepository, EventRepository eventRepository,
			NotificationService notificationService) {
		this.bookingRepository = bookingRepository;
		this.eventRepository = eventRepository;
		this.notificationService = notificationService;
	}

	public ResponseEntity<EventResponse> bookEvent(BookEventRequest eventRequest) {

		Event event = eventRepository.findById(eventRequest.getEventId())
				.orElseThrow(() -> new RuntimeException("Event not found"));

		if (event.getAvailableTickets() < eventRequest.getTicketCount()) {
			throw new RuntimeException("Not enough tickets available");
		}

		event.setAvailableTickets(event.getAvailableTickets() - eventRequest.getTicketCount());
		eventRepository.save(event);

		Booking booking = new Booking();
		booking.setEvent(event);
		booking.setCustomer(eventRequest.getCustomer());
		booking.setTicketCount(eventRequest.getTicketCount());
		booking.setBookingTime(LocalDateTime.now());

		bookingRepository.save(booking);

		notificationService.sendBookingConfirmation(eventRequest.getCustomer(), event, eventRequest.getTicketCount());

		return ResponseEntity.status(HttpStatus.OK)
				.body(new EventResponse("Event Booked Successfully", HttpStatus.OK.value(), true));
	}

	public List<Booking> getBookingsByCustomer(User customer) {
		return bookingRepository.findByCustomerId(customer.getId());
	}

	public List<Booking> getBookingsByEvent(GetBookingsByEventRequest eventRequest) {

		Event event = eventRepository.findById(eventRequest.getEventId())
				.orElseThrow(() -> new RuntimeException("Event not found"));

		if (!event.getOrganizer().getId().equals(eventRequest.getOrganizer())) {
			throw new RuntimeException("You cannot view bookings for this event");
		}

		return bookingRepository.findByEventId(eventRequest.getEventId());
	}
}
