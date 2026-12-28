package org.strategy.payment;

import org.model.Booking;

public interface PaymentStrategy {
	boolean pay(Booking booking);
}
