package com.vcube.eventbooking.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vcube.eventbooking.model.Booking;
import com.vcube.eventbooking.model.Event;

import jakarta.transaction.Transactional;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
	@Transactional
	public void deleteByEvent(Event e);
}
