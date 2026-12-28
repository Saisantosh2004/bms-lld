package org.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class Show {
	public String id;
	public Movie movie;
	public Screen screen;
	public Theatre theatre;
	public Timestamp startTime;

	public List<Seat> getSeats() {
		return screen.getSeats();
	}
}
