package org.strategy.payment;

import org.model.Booking;

public class UpiPaymentStrategy implements PaymentStrategy {

	@Override
	public boolean pay(Booking booking) {
		System.out.println("Paid rupees " + booking.getPrice() + " for booking id " + booking.getId() + "through UPI");
		return true;
	}

}
