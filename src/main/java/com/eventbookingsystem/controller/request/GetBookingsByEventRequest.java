package com.eventbookingsystem.controller.request;

import com.eventbookingsystem.repository.entity.User;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GetBookingsByEventRequest {
	private Long eventId;
	private User organizer;
}
