package org.repo;

import org.model.Booking;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class BookingRepository {
	private Map<UUID, Booking> bookings;
	public BookingRepository() {
		bookings = new HashMap<>();
	}

	public Booking getBooking(UUID id) {
		return bookings.get(id);
	}

	public void save(Booking booking) {
		this.bookings.put(booking.getId(), booking);
	}
}
