package org.service;

import org.enums.BookingStatus;
import org.enums.PaymentType;
import org.enums.SeatStatus;
import org.exception.SeatUnavailableException;
import org.factory.PaymentStrategyFactory;
import org.model.Booking;
import org.model.Seat;
import org.model.Show;
import org.repo.BookingRepository;
import org.strategy.locking.LockProvider;
import org.strategy.payment.PaymentStrategy;

import java.util.List;
import java.util.UUID;

public class BookingService {
	public final BookingRepository bookingRepository;
	private final LockProvider lockProvider;
	private static final long TTL = 5000L;

	public BookingService(BookingRepository bookingRepository, LockProvider lockProvider) {
		this.bookingRepository = bookingRepository;
		this.lockProvider = lockProvider;

	}

	public Booking createBooking(String userId, Show show, List<String> seats) {
		//price calculation
		double price = 0;
		for(String seatId : seats) {
			String key = show.getId() + ":"	+ seatId;
			boolean status = lockProvider.tryLock(key, userId, TTL);
			if(!status) {
				throw new SeatUnavailableException("Unable to book seat " + seatId);
			}
			else {
				show.getScreen().seats.get(seatId).setStatus(SeatStatus.LOCKED);
			}
		}

		for(Seat seat : show.getSeats()) {
			if(!seats.contains(seat.getId())) {
				price += seat.getPrice();
			}
		}
		Booking booking = new Booking(
				UUID.randomUUID(),
				userId,
				show.getId(),
				seats,
				BookingStatus.CREATED,
				price
		);
		bookingRepository.save(booking);
		return booking;
	}

	public void confirmBooking(Booking booking, PaymentType paymentType) {
		if(booking.getStatus() != BookingStatus.CREATED) {
			throw new IllegalStateException("Booking status is not CREATED");
		}

		for(String seatId : booking.getSeatIds()) {
			if(!lockProvider.isLockedBy(seatId, booking.getUserId()) || lockProvider.isLockExpired(seatId)) {
				throw new SeatUnavailableException("Unable to confirm booking " + seatId);
			}
		}

		booking.setPaymentType(paymentType);
		PaymentStrategy paymentStrategy = PaymentStrategyFactory.getPaymentStrategy(paymentType);
		paymentStrategy.pay(booking);
	}

	public Booking getBooking(UUID id) {
		return bookingRepository.getBooking(id);
	}
}
