package org.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.enums.SeatStatus;

@Getter
@Setter
@AllArgsConstructor
public abstract class Seat {
	public String id;
	public double price;
	public SeatStatus status = SeatStatus.AVAILABLE;
}
