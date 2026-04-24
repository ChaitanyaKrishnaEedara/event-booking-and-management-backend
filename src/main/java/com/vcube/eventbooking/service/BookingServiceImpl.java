package com.vcube.eventbooking.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcube.eventbooking.model.Booking;
import com.vcube.eventbooking.repo.BookingRepository;

@Service
public class BookingServiceImpl implements BookingService {
	@Autowired
	BookingRepository bookingRepo;

	@Override
	public List<Booking> getAllBookings() {
		return bookingRepo.findAll();
	}

	@Override
	public Booking getBookingById(Long id) {
		return bookingRepo.findById(id).orElseThrow(() -> new RuntimeException("No booking with the specified Id"));
	}

}
