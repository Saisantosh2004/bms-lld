package org.repo;

import org.model.Screen;
import org.model.Show;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ShowRepository {
	private Map<String, Show> shows;
	public ShowRepository() {
		this.shows = new HashMap<>();
	}

	public void save(Show show) {
		this.shows.put(show.getId(), show);
	}

	public Show getShow(String id) {
		return this.shows.get(id);
	}

	public List<Show> getAllShows() {
		return new ArrayList<>(this.shows.values());
	}
}
