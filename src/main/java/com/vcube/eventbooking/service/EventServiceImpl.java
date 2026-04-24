package com.vcube.eventbooking.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcube.eventbooking.model.Booking;
import com.vcube.eventbooking.model.Event;
import com.vcube.eventbooking.repo.BookingRepository;
import com.vcube.eventbooking.repo.EventRepository;

import jakarta.transaction.Transactional;

@Service
public class EventServiceImpl implements EventService {
	@Autowired
	EventRepository eventRepo;
	@Autowired
	BookingRepository bookingRepo;

	public Event createEvent(Event event) {
		if (event.getAvailableSeats() == null)
			event.setAvailableSeats(event.getTotalSeats());
		return eventRepo.save(event);
	}

	public List<Event> getAllEvents() {
		return eventRepo.findAll();
	}

	public Event getEventById(Long id) {
		return eventRepo.findById(id).orElseThrow(() -> new RuntimeException("Event not found"));
	}

	@Transactional
	public void deleteEvent(Long id) {
		Event event = eventRepo.findById(id).orElseThrow();
		bookingRepo.deleteByEvent(event);
		eventRepo.deleteById(id);
	}

	@Transactional
	public Booking bookSeats(Long eventId, String userName, int seats) {
		Event event = eventRepo.findById(eventId).orElseThrow(() -> new RuntimeException("Event not found"));

		if (event.getAvailableSeats() < seats) {
			throw new RuntimeException("Not enough seats available");
		}

		event.setAvailableSeats(event.getAvailableSeats() - seats);

		Booking booking = Booking.builder().userName(userName).bookingDate(LocalDate.now()).seatsBooked(seats)
				.event(event).build();

		return bookingRepo.save(booking);
	}
}
