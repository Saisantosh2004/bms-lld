package org.strategy.payment;

import org.model.Booking;

public class CardPaymentStrategy implements PaymentStrategy {
	@Override
    public boolean pay(Booking booking) {
		System.out.println("Paid rupees " + booking.getPrice() + " for booking id " + booking.getId() + "through CARD");
		return true;
	}
}
