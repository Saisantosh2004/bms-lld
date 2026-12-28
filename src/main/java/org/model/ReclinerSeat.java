package org.model;

import lombok.Getter;
import org.enums.SeatType;

@Getter
public class ReclinerSeat extends Seat {

	public ReclinerSeat(String id, double price) {
		super(id, price);
	}

	public SeatType getSeatType() {
		return SeatType.RECLINER;
	}
}
