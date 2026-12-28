package org.model;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Getter
@Setter
public class Screen {
	public String id;
	public Map<String, Seat> seats;
	public Screen(String id) {
		this.id = id;
		this.seats = new HashMap<>();
	}

	public void addSeat(Seat seat) {
		this.seats.put(seat.getId(), seat);
	}

	public List<Seat> getSeats() {
		return new ArrayList<>(this.seats.values());
	}
}
