package com.eventbookingsystem.controller.request;

import java.time.LocalDateTime;

import com.eventbookingsystem.repository.entity.Event;
import com.eventbookingsystem.repository.entity.User;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdateEventRequest {
	private Long eventId;
	private Event updatedEvent;
	private User organizer;
	private String title;
	private String description;
	private String location;
	private LocalDateTime eventDate;
	private Double price;

}
