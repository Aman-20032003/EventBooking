package com.eventbookingsystem.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.eventbookingsystem.controller.request.DeleteEventRequest;
import com.eventbookingsystem.controller.request.UpdateEventRequest;
import com.eventbookingsystem.controller.response.EventResponse;
import com.eventbookingsystem.repository.UserRepository;
import com.eventbookingsystem.repository.entity.Event;
import com.eventbookingsystem.repository.entity.User;
import com.eventbookingsystem.service.EventService;

@RestController
@RequestMapping("/events")
public class EventController {

	private final EventService eventService;

	public EventController(EventService eventService) {
		this.eventService = eventService;
	
	}

	@PutMapping("/{eventId}")
	public ResponseEntity<EventResponse> updateEvent(@RequestBody UpdateEventRequest eventRequest) {
		return eventService.updateEvent(eventRequest);
	}

	@DeleteMapping("/{eventId}")
	public ResponseEntity<EventResponse> deleteEvent(@RequestBody DeleteEventRequest deleteEventRequest) {

		return eventService.deleteEvent(deleteEventRequest);
	}

	@GetMapping
	public ResponseEntity<List<Event>> getAllEvents() {
		return ResponseEntity.ok(eventService.getAllEvents());
	}

	@GetMapping("/{eventId}")
	public ResponseEntity<Event> getEventById(@PathVariable Long eventId) {
		return ResponseEntity.ok(eventService.getEventById(eventId));
	}
}