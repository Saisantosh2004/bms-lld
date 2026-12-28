package org.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import org.enums.BookingStatus;
import org.enums.PaymentType;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
public class Booking {
	public UUID id;
	public String userId;
	public String show;
	public List<String> seatIds;
	public BookingStatus status;
	public PaymentType paymentType;
	public double price;

	public Booking(UUID id, String userId, String show, List<String> seatIds, BookingStatus bookingStatus, double price) {
		this.id = id;
		this.userId = userId;
		this.show = show;
		this.seatIds = seatIds;
		this.status = bookingStatus;
		this.price = price;
	}
}
