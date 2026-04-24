package com.vcube.eventbooking.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.eventbooking.model.Booking;
import com.vcube.eventbooking.model.Event;
import com.vcube.eventbooking.service.EventService;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/events")
public class EventController {
	@Autowired
	EventService service;

	@PostMapping
	public ResponseEntity<Event> createEvent(@RequestBody Event event) {
		return ResponseEntity.ok(service.createEvent(event));
	}

	@GetMapping
	public ResponseEntity<List<Event>> getAllEvents() {
		return ResponseEntity.ok(service.getAllEvents());
	}

	@GetMapping("/{eventId}")
	public ResponseEntity<Event> getEventById(@PathVariable Long eventId) {
		return ResponseEntity.ok(service.getEventById(eventId));
	}

	@DeleteMapping("/{id}")
	public void deleteEventById(@PathVariable Long id) {
		service.deleteEvent(id);
	}

	@PostMapping("/{eventId}/book")
	public ResponseEntity<Booking> bookSeats(@PathVariable Long eventId, @RequestParam String userName,
			@RequestParam int seats) {
		return ResponseEntity.ok(service.bookSeats(eventId, userName, seats));
	}
}
