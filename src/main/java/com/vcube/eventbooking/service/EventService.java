package com.vcube.eventbooking.service;

import java.util.List;

import com.vcube.eventbooking.model.Booking;
import com.vcube.eventbooking.model.Event;

public interface EventService {
	public Event createEvent(Event event);

	public List<Event> getAllEvents();

	public Event getEventById(Long id);

	public void deleteEvent(Long id);

	public Booking bookSeats(Long eventId, String userName, int seats);
}
