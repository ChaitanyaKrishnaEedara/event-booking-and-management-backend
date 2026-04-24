package com.vcube.eventbooking.service;

import java.util.List;

import com.vcube.eventbooking.model.Booking;

public interface BookingService {
	public List<Booking> getAllBookings();
	
	public Booking getBookingById(Long id);
}
