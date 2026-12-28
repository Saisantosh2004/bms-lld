package org.model;

import lombok.Getter;
import org.enums.SeatType;

@Getter
public class RegularSeat extends Seat{
	public RegularSeat(String id, double price){
		super(id, price);
	}

	public SeatType getSeatType(){
		return SeatType.REGULAR;
	}
}
