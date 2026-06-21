package com.eventbookingsystem.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.eventbookingsystem.controller.request.DeleteEventRequest;
import com.eventbookingsystem.controller.request.UpdateEventRequest;
import com.eventbookingsystem.controller.response.EventResponse;
import com.eventbookingsystem.repository.BookingRepository;
import com.eventbookingsystem.repository.EventRepository;
import com.eventbookingsystem.repository.entity.Booking;
import com.eventbookingsystem.repository.entity.Event;
import com.eventbookingsystem.repository.entity.User;

@Service
public class EventService {

	private final EventRepository eventRepository;
	private final BookingRepository bookingRepository;
	private final NotificationService notificationService;

	public EventService(EventRepository eventRepository, BookingRepository bookingRepository,
			NotificationService notificationService) {
		this.eventRepository = eventRepository;
		this.bookingRepository = bookingRepository;
		this.notificationService = notificationService;
	}

	public ResponseEntity<EventResponse> updateEvent(UpdateEventRequest updatedEvent) {

		Event event = eventRepository.findById(updatedEvent.getEventId())
				.orElseThrow(() -> new RuntimeException("Event not found"));

		if (!event.getOrganizer().getId().equals(updatedEvent.getOrganizer().getId())) {
			throw new RuntimeException("You cannot update this event");
		}

		event.setTitle(updatedEvent.getTitle());
		event.setDescription(updatedEvent.getDescription());
		event.setLocation(updatedEvent.getLocation());
		event.setEventDate(updatedEvent.getEventDate());
		event.setPrice(updatedEvent.getPrice());

		Event savedEvent = eventRepository.save(event);

		List<Booking> bookings = bookingRepository.findByEventId(updatedEvent.getEventId());

		notificationService.notifyEventUpdate(bookings, savedEvent);
		return ResponseEntity.ok(new EventResponse("Event Upadted Successfully", HttpStatus.OK.value(), true));

	}

	public ResponseEntity<EventResponse> deleteEvent(DeleteEventRequest deleteEventRequest) {

		Event event = eventRepository.findById(deleteEventRequest.getEventId())
				.orElseThrow(() -> new RuntimeException("Event not found"));

		if (!event.getOrganizer().getId().equals(deleteEventRequest.getOrganizer().getId())) {
			throw new RuntimeException("You cannot delete this event");
		}

		eventRepository.delete(event);
		return ResponseEntity.ok(new EventResponse("Event Deleted Successfully", HttpStatus.OK.value(), true));
	}

	public List<Event> getAllEvents() {
		return eventRepository.findAll();
	}

	public Event getEventById(Long eventId) {
		return eventRepository.findById(eventId).orElseThrow(() -> new RuntimeException("Event not found"));
	}
}
