package org.service;

import org.model.Movie;
import org.model.Screen;
import org.model.Seat;
import org.model.Theatre;
import org.repo.MovieRepository;
import org.repo.TheatreRepository;

public class TheatreService {
	public final TheatreRepository theatreRepository;

	public TheatreService(TheatreRepository theatreRepository) {
		this.theatreRepository = theatreRepository;
	}

	public Theatre getTheatre(String id) {
		return theatreRepository.get(id);
	}

	public Theatre createTheatre(String id, String name) {
		Theatre t = new Theatre(id, name);
		theatreRepository.save(t);
		return t;
	}

	public void addScreen(String theatreId, Screen screen) {
		theatreRepository.get(theatreId).addScreen(screen);
	}

	public void addSeat(String theatreId, String screenId, Seat seat) {
		theatreRepository.get(theatreId).getScreen(screenId).addSeat(seat);
	}
}
