package com.eventbookingsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.eventbookingsystem.repository.entity.Event;

public interface EventRepository extends JpaRepository<Event, Long> {

}
